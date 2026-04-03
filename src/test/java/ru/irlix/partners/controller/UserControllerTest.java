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
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.util.MultiValueMap;
import ru.irlix.partners.model.State;
import ru.irlix.partners.model.User;
import ru.irlix.partners.service.StateService;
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
public class UserControllerTest {

    @Mock
    UserService userService;
    @Mock
    StateService stateService;
    @InjectMocks
    UserController userController;
    @Autowired
    private MockMvc mockMvc;

    private User user;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(userController).build();
        user = ModelCreater.createFakeUser();
    }

    @Test
    @DisplayName("GET /user/list возвращает шаблон представления 'page'")
    void getList() throws Exception {

        Page<User> page = new PageImpl<>(List.of(user));
        doReturn(page).when(userService).getAll(
                PageDataBuilder.createPage(
                        Optional.of(1),
                        Optional.of(10),
                        Optional.of("firstname"),
                        Optional.of("asc")
                )
        );

        ResultActions result = mockMvc.perform(
                get("/user/list")
                        .param("page", "1")
                        .param("size", "10")
                        .param("sort", "firstname")
                        .param("dir", "asc")
                )
                .andExpect(status().isOk()).andDo(print())
                .andExpect(view().name("page"));

        Assert.assertEquals(page, result.andReturn().getModelAndView().getModel().get("items"));
        Assert.assertEquals("user/list", result.andReturn().getModelAndView().getModel().get("page"));
    }

    @Test
    @DisplayName("GET /{id} возвращает шаблон представления 'page'")
    void getOne() throws Exception {

        doReturn(user).when(userService).get(user.getId());

        ResultActions result = mockMvc.perform(get("/user/" + user.getId()))
                .andExpect(status().isOk()).andDo(print())
                .andExpect(view().name("page"));

        Assert.assertEquals(user, result.andReturn().getModelAndView().getModel().get("user"));
        Assert.assertEquals("user/showUser", result.andReturn().getModelAndView().getModel().get("page"));
    }

    @Test
    @DisplayName("GET /edit/{id} возвращает шаблон представления 'page'")
    void getEdit() throws Exception {

        doReturn(user).when(userService).get(user.getId());

        List <State> states = List.of(ModelCreater.createFakeState());
        doReturn(states).when(stateService).getAll();

        ResultActions result = mockMvc.perform(get("/user/edit/" + user.getId()))
                .andExpect(status().isOk()).andDo(print())
                .andExpect(view().name("page"));

        Assert.assertEquals(user, result.andReturn().getModelAndView().getModel().get("user"));
        Assert.assertEquals(states, result.andReturn().getModelAndView().getModel().get("states"));
        Assert.assertEquals("user/edit", result.andReturn().getModelAndView().getModel().get("page"));
    }

    @Test
    @DisplayName("POST /{id} обновление пользователя")
    public void updateUser() throws Exception {
        State state = ModelCreater.createFakeState();

        doReturn(user).when(userService).update(user);
        doReturn(state).when(stateService).get(user.getState().getId());

        MultiValueMap<String, String> values =  ModelCreater.objectToParams(user);
        values.set("stateId", state.getId().toString());
        values.remove("state");

        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.post("/user/update/" + user.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .param("state.id", user.getState().getId().toString())
                        .params(values)
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isFound()).andDo(print())
                .andReturn();

        Object [] objects = result.getModelAndView().getModel().values().toArray();
        Assert.assertEquals(user, objects[0]);
    }

}
