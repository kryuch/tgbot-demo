package ru.irlix.partners.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.irlix.partners.model.Response;

import java.beans.PropertyChangeListener;

public interface ResponseService {
    Page<Response> getAll(Pageable pageable);

    Response save(Response response);

    void addPropertyChangeListener(PropertyChangeListener pcl);

    Response getByUserId(Long userId);
}
