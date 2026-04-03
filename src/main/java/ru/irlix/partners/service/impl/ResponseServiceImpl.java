package ru.irlix.partners.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.irlix.partners.data.repository.ResponseRepository;
import ru.irlix.partners.mapper.ResponseEntityMapper;
import ru.irlix.partners.model.Response;
import ru.irlix.partners.service.ResponseService;

import javax.annotation.PostConstruct;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

@Service
@RequiredArgsConstructor
public class ResponseServiceImpl implements ResponseService {

    private final ResponseRepository responseRepository;
    private final ResponseEntityMapper responseEntityMapper;
    private PropertyChangeSupport support;

    @PostConstruct
    public void init() {
        support = new PropertyChangeSupport(this);
    }

    public void addPropertyChangeListener(PropertyChangeListener pcl) {
        support.addPropertyChangeListener(pcl);
    }

    @Override
    public Response getByUserId(Long userId) {
        return responseEntityMapper.fromEntity(responseRepository.findFirstByUserIdOrderByCreatedAtDesc(userId));
    }


    @Override
    public Page<Response> getAll(Pageable pageable) {
        return responseRepository.findAll(pageable).map(responseEntityMapper::fromEntity);
    }

    @Override
    @Transactional
    public Response save(Response response) {
        support.firePropertyChange("responce", null, response);
        return responseEntityMapper.fromEntity(responseRepository.save(responseEntityMapper.toEntity(response)));
    }

}
