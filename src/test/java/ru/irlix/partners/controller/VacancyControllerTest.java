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
import ru.irlix.partners.model.Vacancy;
import ru.irlix.partners.service.VacancyService;
import ru.irlix.partners.util.ModelCreater;
import ru.irlix.partners.util.PageDataBuilder;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doReturn;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@ExtendWith(MockitoExtension.class)
public class VacancyControllerTest {

    @Mock
    VacancyService vacancyService;
    @InjectMocks
    VacancyController vacancyController;
    @Autowired
    private MockMvc mockMvc;

    private Vacancy vacancyItem;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(vacancyController).build();
        vacancyItem = ModelCreater.createFakeVacancy();
    }

    @Test
    @DisplayName("GET /vacancy/list возвращает шаблон представления 'page'")
    void getList() throws Exception {

        Page<Vacancy> page = new PageImpl<>(List.of(vacancyItem));
        doReturn(page).when(vacancyService).getAll(
                PageDataBuilder.createPage(
                        Optional.of(1),
                        Optional.of(10),
                        Optional.of("createdAt"),
                        Optional.of("asc")
                )
        );

        ResultActions result = mockMvc.perform(
                        get("/vacancy/list")
                                .param("page", "1")
                                .param("size", "10")
                                .param("sort", "createdAt")
                                .param("dir", "asc")
                )
                .andExpect(status().isOk()).andDo(print())
                .andExpect(view().name("page"));

        Assert.assertEquals(page, result.andReturn().getModelAndView().getModel().get("items"));
        Assert.assertEquals("page", result.andReturn().getModelAndView().getViewName());
        Assert.assertEquals("vacancy/list", result.andReturn().getModelAndView().getModel().get("page"));
    }


    @Test
    @DisplayName("GET /edit/{id} возвращает шаблон представления 'page'")
    void getEdit() throws Exception {

        doReturn(vacancyItem).when(vacancyService).get(vacancyItem.getId());

        ResultActions result = mockMvc.perform(get("/vacancy/edit/" + vacancyItem.getId()))
                .andExpect(status().isOk()).andDo(print())
                .andExpect(view().name("page"));

        Assert.assertEquals(vacancyItem, result.andReturn().getModelAndView().getModel().get("item"));
        Assert.assertEquals("page", result.andReturn().getModelAndView().getViewName());
        Assert.assertEquals("vacancy/edit", result.andReturn().getModelAndView().getModel().get("page"));
    }

    @Test
    @DisplayName("POST /update/{id} обновление вакансии")
    public void updateVacancy() throws Exception {
        doNothing().when(vacancyService).save(vacancyItem);

        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.post("/vacancy/update/" + vacancyItem.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .params(ModelCreater.objectToParams(vacancyItem))
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isFound()).andDo(print())
                .andReturn();

        Object [] objects = result.getModelAndView().getModel().values().toArray();
        Assert.assertEquals(vacancyItem, objects[0]);
        Assert.assertEquals("redirect:/vacancy/list", result.getModelAndView().getViewName());
    }

    @Test
    @DisplayName("POST /add добавление вакансии")
    public void addVacancy() throws Exception {
        doNothing().when(vacancyService).create(vacancyItem);

        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.post("/vacancy/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .params(ModelCreater.objectToParams(vacancyItem))
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isFound()).andDo(print())
                .andReturn();

        Object [] objects = result.getModelAndView().getModel().values().toArray();
        Assert.assertEquals(vacancyItem, objects[0]);
        Assert.assertEquals("redirect:/vacancy/list", result.getModelAndView().getViewName());
    }

    @Test
    @DisplayName("POST /delete/id удаление вакансии")
    public void deleteVacancy() throws Exception {
        doNothing().when(vacancyService).remove(vacancyItem.getId());

        MvcResult result =
                mockMvc.perform(MockMvcRequestBuilders.post("/vacancy/delete/" + vacancyItem.getId()))
                .andExpect(status().isFound()).andDo(print())
                .andReturn();

        Assert.assertEquals("redirect:/vacancy/list", result.getModelAndView().getViewName());
    }

    @Test
    @DisplayName("POST /restore/id восстановление вакансии")
    public void restoreVacancy() throws Exception {
        doNothing().when(vacancyService).restore(vacancyItem.getId());

        MvcResult result =
                mockMvc.perform(MockMvcRequestBuilders.post("/vacancy/restore/" + vacancyItem.getId()))
                        .andExpect(status().isFound()).andDo(print())
                        .andReturn();

        Assert.assertEquals("redirect:/vacancy/list", result.getModelAndView().getViewName());
    }
}

