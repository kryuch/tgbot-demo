package ru.irlix.partners.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.joda.JodaModule;
import org.joda.time.LocalDateTime;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import ru.irlix.partners.model.*;
import ru.irlix.partners.model.statistic.ClickCommandType;
import ru.irlix.partners.model.statistic.Command;
import ru.irlix.partners.model.statistic.Log;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;

public class ModelCreater {

    public static User createFakeUser() {
        User user = new User();
        user.setId(1L);
        user.setFirstname("Oleg");
        user.setLastname("Kryuchin");
        user.setTelegramId(1234567L);
        user.setEmail("kryuchov@gmail.com");
        user.setOrganisation("Irlix");
        user.setPermissions(9L);
        user.setUsername("kryuch");
        user.setState(createFakeState());
        user.setStateid(Math.toIntExact(user.getState().getId()));
        return user;
    }

    public static State createFakeState() {
        State state = new State();
        state.setId(1L);
        state.setRegValue(RegisterStateValue.REGISTER_OPENED);
        state.setValue("tst");
        state.setParam("tst");
        return state;
    }

    public static Feedback createFakeService() {
        Feedback feedback = new Feedback(1L, new User(), "TEST");
        feedback.setId(1L);
        return feedback;
    }

    public static Log createFakeLog() {
        Log log = new Log();
        log.setCommand(ClickCommandType.OTHER);
        log.setCreatedAt(LocalDateTime.now());
        log.setActual(true);
        log.setParameter("tst");
        log.setUser(new User());
        return log;
    }

    public static Command createFakeStatistic() {
        Command command = new Command(ClickCommandType.OTHER, "", 5L);
        Command subCommand = new Command(ClickCommandType.OTHER, "Test", 5L);
        command.setTitle("Title");
        command.setItems(List.of(subCommand));
        return command;
    }

    public static News createFakeNews() {
        News news = new News();
        news.setId(1L);
        news.setStatus(1);
        news.setTitle("TST");
        news.setText("Test");
        return news;
    }

    public static Response createFakeResponce() {
        Response response = new Response();
        response.setUser(createFakeUser());
        response.setId(1L);
        return response;
    }

    public static Vacancy createFakeVacancy() {
        Vacancy vacancy = new Vacancy();
        vacancy.setId(1L);
        vacancy.setTitle("TST");
        vacancy.setText("Test");
        vacancy.setActual(true);
        return vacancy;
    }

    public static Technology createFakeTechnology() {
        Technology technology = new Technology();
        technology.setId(1L);
        technology.setName("TST");
        return technology;
    }

    public static Setting createFakeSetting() {
        Setting setting = new Setting();
        setting.setCode("code");
        setting.setValue("TST");
        return setting;
    }

    public static MultiValueMap<String, String> objectToParams(Object object) {
        MultiValueMap<String, String> valueMap = new LinkedMultiValueMap<>();
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JodaModule());
        objectMapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
        objectMapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS"));

// Ваш остальной код
        for (Map.Entry<String, Object> entry : objectMapper.convertValue(object, new TypeReference<Map<String, Object>>() {}).entrySet()) {
            if (entry.getValue() != null)
                valueMap.add(entry.getKey(), entry.getValue().toString());
        }
        return valueMap;
    }
}
