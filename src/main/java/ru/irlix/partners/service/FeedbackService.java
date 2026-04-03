package ru.irlix.partners.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import ru.irlix.partners.model.BaseModel;
import ru.irlix.partners.model.Feedback;

public interface FeedbackService {

    Page<Feedback> getAll(Pageable pageable);

    void add(Feedback feedback);
}
