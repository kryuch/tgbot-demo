package ru.irlix.partners.bot.unit;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import ru.irlix.partners.bot.util.DefaultGenerator;
import ru.irlix.partners.data.entity.FeedbackEntity;
import ru.irlix.partners.data.entity.UserEntity;
import ru.irlix.partners.data.repository.FeedbackRepository;
import ru.irlix.partners.mapper.FeedbackEntityMapper;
import ru.irlix.partners.model.Feedback;
import ru.irlix.partners.model.User;
import ru.irlix.partners.service.impl.FeedbackServiceImpl;

import java.util.Collections;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class FeedbackServiceImplTest {

    @Mock
    private FeedbackRepository feedbackRepository;

    @Mock
    private FeedbackEntityMapper feedbackEntityMapper;

    @InjectMocks
    private FeedbackServiceImpl feedbackService;

    private Feedback feedback;
    private FeedbackEntity feedbackEntity;
    private DefaultGenerator defaultGenerator = new DefaultGenerator();

    @BeforeEach
    public void prepareMockObjects() {

        User user = new User();
        user.setId(1L);

        UserEntity userEntity = defaultGenerator.getDefaultUserEntity();

        feedback = new Feedback();
        feedback.setId(userEntity.getId());
        feedback.setText("text");
        feedback.setUser(user);

        feedbackEntity = new FeedbackEntity();
        feedbackEntity.setText(feedback.getText());
        feedbackEntity.setUser(userEntity);
    }

    @Test
    public void testGetAll() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<FeedbackEntity> feedbackEntities = new PageImpl<>(Collections.singletonList(feedbackEntity));
        when(feedbackRepository.findAll(pageable)).thenReturn(feedbackEntities);

        when(feedbackEntityMapper.fromEntity(feedbackEntity)).thenReturn(feedback);

        Page<Feedback> result = feedbackService.getAll(pageable);

        assertThat(result.getContent().size()).isEqualTo(1);
        assertThat(result.getContent().get(0)).isEqualTo(feedback);
    }

    @Test
    public void testAdd() {
        when(feedbackEntityMapper.toEntity(feedback)).thenReturn(feedbackEntity);

        feedbackService.add(feedback);

        verify(feedbackEntityMapper, times(1)).toEntity(feedback);
        verify(feedbackRepository, times(1)).save(feedbackEntity);
    }
}

