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
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import ru.irlix.partners.model.Response;
import ru.irlix.partners.service.ResponseService;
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
public class ResponcesControllerTest {

    @Mock
    ResponseService responseService;
    @InjectMocks
    ResponcesController responcesController;
    @Autowired
    private MockMvc mockMvc;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(responcesController).build();
    }

    @Test
    @DisplayName("GET /responce/list возвращает шаблон представления 'page'")
    void getList() throws Exception {

        Page<Response> page = new PageImpl<>(List.of(ModelCreater.createFakeResponce()));
        doReturn(page).when(responseService).getAll(
                PageDataBuilder.createPage(
                        Optional.of(1),
                        Optional.of(10),
                        Optional.of("createdAt"),
                        Optional.of("asc")
                )
        );

        ResultActions result = mockMvc.perform(
                        get("/responce/list")
                                .param("page", "1")
                                .param("size", "10")
                                .param("sort", "createdAt")
                                .param("dir", "asc")
                )
                .andExpect(status().isOk()).andDo(print())
                .andExpect(view().name("page"));

        Assert.assertEquals(page, result.andReturn().getModelAndView().getModel().get("items"));
        Assert.assertEquals("page", result.andReturn().getModelAndView().getViewName());
        Assert.assertEquals("responce/list", result.andReturn().getModelAndView().getModel().get("page"));
    }

}
