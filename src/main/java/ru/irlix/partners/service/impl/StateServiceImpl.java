package ru.irlix.partners.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.irlix.partners.data.entity.StateEntity;
import ru.irlix.partners.data.repository.StateRepository;
import ru.irlix.partners.mapper.StateEntityMapper;
import ru.irlix.partners.model.State;
import ru.irlix.partners.service.StateService;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
@RequiredArgsConstructor
public class StateServiceImpl implements StateService {

    private final StateRepository stateRepository;
    private final StateEntityMapper stateEntityMapper;

    @Override
    public List<State> getAll() {
        return stateEntityMapper.fromEntityList(
                StreamSupport.stream(stateRepository.findAll().spliterator(), false)
                        .collect(Collectors.toList())
        );
    }

    @Override
    public List<State> getActual() {
        return null;
    }

    @Override
    public State get(Long id) {
        return stateEntityMapper.fromEntity(stateRepository.findById(id).orElse(new StateEntity()));
    }

    @Override
    public void save(State state) {
        stateRepository.save(stateEntityMapper.toEntity(state));
    }

    @Override
    public void remove(Long id) {
        stateRepository.deleteById(id);
    }
}
