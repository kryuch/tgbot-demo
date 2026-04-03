package ru.irlix.partners.controller;

import org.junit.Assert;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;
import ru.irlix.partners.model.statistic.Command;
import ru.irlix.partners.model.statistic.Log;
import ru.irlix.partners.model.User;
import ru.irlix.partners.model.statistic.ClickCommandType;
import ru.irlix.partners.model.statistic.Filter;
import ru.irlix.partners.service.LogService;
import ru.irlix.partners.service.UserService;
import ru.irlix.partners.util.ModelCreater;
import ru.irlix.partners.util.PageDataBuilder;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.doReturn;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@ExtendWith(MockitoExtension.class)
public class LogControllerTest {

    @Mock
    LogService logService;
    @Mock
    UserService userService;
    @InjectMocks
    LogController logController;
    @Autowired
    private MockMvc mockMvc;

    @BeforeEach
    public void setup() {
        this.mockMvc = MockMvcBuilders.standaloneSetup(logController).build();
    }

    @Test
    @DisplayName("GET /logs/list возвращает шаблон представления 'page'")
    void getList() throws Exception {

        Page<Log> page = new PageImpl<>(List.of(ModelCreater.createFakeLog()));
        Filter filter = new Filter();

        doReturn(page).when(logService).getAll(
                filter,
                PageDataBuilder.createPage(
                        Optional.of(1),
                        Optional.of(10),
                        Optional.of("id"),
                        Optional.of("asc")
                )
        );

        List <User> users = List.of(ModelCreater.createFakeUser());
        doReturn(users).when(userService).getAll();

        MockHttpSession mockHttpSession = new MockHttpSession();
        mockHttpSession.setAttribute("filter", filter);

        ResultActions result = mockMvc.perform(
                        MockMvcRequestBuilders.get("/logs/list")
                                .param("page", "1")
                                .param("size", "10")
                                .param("sort", "id")
                                .param("dir", "asc")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(new ObjectMapper().writeValueAsString(filter))
                                .accept(MediaType.TEXT_HTML)
                                .with(request -> {
                                    request.setSession(mockHttpSession);
                                    return request;
                                })
                )
                .andExpect(status().isOk()).andDo(print())
                .andExpect(view().name("page"));

        Assert.assertEquals(page, result.andReturn().getModelAndView().getModel().get("items"));
        Assert.assertEquals(filter, result.andReturn().getModelAndView().getModel().get("filter"));
        Assert.assertEquals("logs/list", result.andReturn().getModelAndView().getModel().get("page"));
        Assert.assertArrayEquals(
                ClickCommandType.values(),
                (ClickCommandType[]) result.andReturn().getModelAndView().getModel().get("commands")
        );
    }

    @Test
    @DisplayName("GET /log/statistic возвращает шаблон представления 'page'")
    void getStatistic() throws Exception {
        List <Command> commands = List.of(ModelCreater.createFakeStatistic());
        doReturn(commands).when(logService).getCommandStatistic(new Filter());

        ResultActions result = mockMvc.perform(get("/logs/statistic/"))
                .andExpect(status().isOk()).andDo(print())
                .andExpect(view().name("page"));

        Assert.assertEquals(commands, result.andReturn().getModelAndView().getModel().get("items"));
        Assert.assertEquals("logs/statistic", result.andReturn().getModelAndView().getModel().get("page"));
    }

}
