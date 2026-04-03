package ru.irlix.partners.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.joda.JodaModule;
import org.junit.Assert;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import ru.irlix.partners.model.Setting;
import ru.irlix.partners.model.SettingsWrapper;
import ru.irlix.partners.service.SettingService;
import ru.irlix.partners.util.ModelCreater;

import java.util.List;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.doReturn;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@ExtendWith(MockitoExtension.class)
public class SettingsControllerTest {

    @Mock
    SettingService settingService;
    @InjectMocks
    SettingsController settingsController;
    @Autowired
    private MockMvc mockMvc;

    private Setting settingItem;

    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(settingsController).build();
        settingItem = ModelCreater.createFakeSetting();
    }

    @Test
    @DisplayName("GET /settings/list возвращает шаблон представления 'page'")
    void getList() throws Exception {

        List<Setting> settingList = List.of(settingItem);
        doReturn(settingList).when(settingService).getAll();

        ResultActions result = mockMvc.perform(get("/settings/list"))
                .andExpect(status().isOk()).andDo(print())
                .andExpect(view().name("page"));

        Assert.assertEquals(new SettingsWrapper(settingList), result.andReturn().getModelAndView().getModel().get("items"));
        Assert.assertEquals("page", result.andReturn().getModelAndView().getViewName());
        Assert.assertEquals("settings/list", result.andReturn().getModelAndView().getModel().get("page"));
    }

    @Test
    @DisplayName("POST /save/ обновление настройки")
    public void saveSetting() throws Exception {
        SettingsWrapper settingsWrapper = new SettingsWrapper(List.of(settingItem));
        doNothing().when(settingService).save(settingsWrapper);

        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JodaModule());
        objectMapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);

        MvcResult result = mockMvc.perform(MockMvcRequestBuilders.post("/settings/save")
                        .contentType(MediaType.APPLICATION_JSON)
                        .param("settings[0].code", settingsWrapper.getSettings().get(0).getCode())
                        .param("settings[0].value", settingsWrapper.getSettings().get(0).getValue())
                       .accept(MediaType.APPLICATION_JSON)
                    )
                .andExpect(status().isFound())
                .andDo(print())
                .andReturn();

        Object [] objects = result.getModelAndView().getModel().values().toArray();
        Assert.assertEquals(settingsWrapper, objects[0]);
        Assert.assertEquals("redirect:/settings/list", result.getModelAndView().getViewName());
    }
}
