package ru.irlix.partners.service;

import ru.irlix.partners.model.Setting;
import ru.irlix.partners.model.SettingsWrapper;

import java.util.List;

public interface SettingService {

    List<Setting> getAll();

    SettingsWrapper getWrapper();

    void save(SettingsWrapper wrapper);

    Setting getByCode(String code);
}
