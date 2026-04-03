package ru.irlix.partners.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ru.irlix.partners.data.repository.FeedbackRepository;
import ru.irlix.partners.mapper.FeedbackEntityMapper;
import ru.irlix.partners.model.Feedback;
import ru.irlix.partners.service.FeedbackService;

@Slf4j
@Service
@RequiredArgsConstructor
public class FeedbackServiceImpl implements FeedbackService {

    private final FeedbackRepository feedbackRepository;

    private final FeedbackEntityMapper feedbackEntityMapper;

    @Override
    public Page<Feedback> getAll(Pageable pageable) {
        return feedbackRepository.findAll(pageable).map(feedbackEntityMapper::fromEntity);
    }

    @Override
    public void add(Feedback feedback) {
        feedback.setActual(true);
        feedbackRepository.save(feedbackEntityMapper.toEntity(feedback));
    }
}
