package ru.irlix.partners.service;

import ru.irlix.partners.model.State;

import java.util.List;

public interface StateService {

    List<State> getAll();

    List<State> getActual();

    State get(Long id);

    void save(State state);

    void remove(Long id);
}
