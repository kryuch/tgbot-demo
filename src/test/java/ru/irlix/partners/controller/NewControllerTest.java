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
import ru.irlix.partners.model.News;
import ru.irlix.partners.service.NewsService;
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
public class NewControllerTest {

    @Mock
    NewsService newsService;
    @InjectMocks
    NewsController newsController;
    @Autowired
    private MockMvc mockMvc;

    private News newsItem;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(newsController).build();
        newsItem = ModelCreater.createFakeNews();
    }

    @Test
    @DisplayName("GET /news/list возвращает шаблон представления 'page'")
    void getList() throws Exception {

        Page<News> page = new PageImpl<>(List.of(newsItem));
        doReturn(page).when(newsService).getAll(
                PageDataBuilder.createPage(
                        Optional.of(1),
                        Optional.of(10),
                        Optional.of("publishedAt"),
                        Optional.of("asc")
                )
        );

        ResultActions result = mockMvc.perform(
                        get("/news/list")
                                .param("page", "1")
                                .param("size", "10")
                                .param("sort", "publishedAt")
                                .param("dir", "asc")
                )
                .andExpect(status().isOk()).andDo(print())
                .andExpect(view().name("page"));

        Assert.assertEquals(page, result.andReturn().getModelAndView().getModel().get("items"));
        Assert.assertEquals("page", result.andReturn().getModelAndView().getViewName());
        Assert.assertEquals("news/list", result.andReturn().getModelAndView().getModel().get("page"));
    }


    @Test
    @DisplayName("GET /edit/{id} возвращает шаблон представления 'page'")
    void getEdit() throws Exception {

        doReturn(newsItem).when(newsService).get(newsItem.getId());

        ResultActions result = mockMvc.perform(get("/news/edit/" + newsItem.getId()))
                .andExpect(status().isOk()).andDo(print())
                .andExpect(view().name("page"));

        Assert.assertEquals(newsItem, result.andReturn().getModelAndView().getModel().get("item"));
        Assert.assertEquals("page", result.andReturn().getModelAndView().getViewName());
        Assert.assertEquals("news/edit", result.andReturn().getModelAndView().getModel().get("page"));
    }

    @Test
    @DisplayName("POST /update/{id} обновление новости")
    public void updateNews() throws Exception {
        doNothing().when(newsService).save(newsItem);

        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.post("/news/update/" + newsItem.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .params(ModelCreater.objectToParams(newsItem))
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isFound())
                .andDo(print())
                .andReturn();
        Object[] objects = result.getModelAndView().getModel().values().toArray();
        Assert.assertEquals(newsItem, objects[0]);
        Assert.assertEquals("redirect:/news/list", result.getModelAndView().getViewName());
    }

    @Test
    @DisplayName("POST /add добавление новости")
    public void addNews() throws Exception {
        doNothing().when(newsService).save(newsItem);

        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.post("/news/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .params(ModelCreater.objectToParams(newsItem))
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isFound()).andDo(print())
                .andReturn();

        Object[] objects = result.getModelAndView().getModel().values().toArray();
        Assert.assertEquals(newsItem, objects[0]);
        Assert.assertEquals("redirect:/news/list", result.getModelAndView().getViewName());
    }

    @Test
    @DisplayName("POST /delete/id удаление новости")
    public void deleteNews() throws Exception {
        doNothing().when(newsService).remove(newsItem.getId());

        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.post("/news/delete/" + newsItem.getId())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isFound()).andDo(print())
                .andReturn();

        Assert.assertEquals("redirect:/news/list", result.getModelAndView().getViewName());
    }

    @Test
    @DisplayName("POST /send/id отправка новости")
    public void sendNews() throws Exception {
        doNothing().when(newsService).send(newsItem.getId());

        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.post("/news/send/" + newsItem.getId())
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isFound()).andDo(print())
                .andReturn();

        Assert.assertEquals("redirect:/news/list", result.getModelAndView().getViewName());
    }
}
