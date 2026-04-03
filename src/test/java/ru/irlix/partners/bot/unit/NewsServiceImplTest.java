package ru.irlix.partners.bot.unit;

import org.joda.time.LocalDateTime;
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
import ru.irlix.partners.data.entity.NewsEntity;
import ru.irlix.partners.data.entity.UserEntity;
import ru.irlix.partners.data.repository.NewsRepository;
import ru.irlix.partners.data.repository.UserRepository;
import ru.irlix.partners.mapper.NewsEntityMapper;
import ru.irlix.partners.model.Message;
import ru.irlix.partners.model.News;
import ru.irlix.partners.service.impl.NewsServiceImpl;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class NewsServiceImplTest {

    @Mock
    private NewsRepository newsRepository;

    @Mock
    private NewsEntityMapper newsEntityMapper;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private NewsServiceImpl newsService;

    private News news;
    private NewsEntity newsEntity;
    private UserEntity userEntity;
    private DefaultGenerator defaultGenerator = new DefaultGenerator();

    @BeforeEach
    public void prepareMockObjects() {
        news = new News();
        news.setId(1L);
        news.setTitle("test");
        news.setText("test");
        news.setStatus(1);
        news.setPublishedAt(LocalDateTime.now());
        news.setCreatedAt(LocalDateTime.now());

        newsEntity = new NewsEntity();
        newsEntity.setId(1L);
        newsEntity.setTitle("test");
        newsEntity.setText("test");
        newsEntity.setStatus(1);

        userEntity = defaultGenerator.getDefaultUserEntity();

    }

    @Test
    public void testGetAll() {
        Pageable pageable = PageRequest.of(0, 10);
        Page<NewsEntity> newsEntities = new PageImpl<>(Collections.singletonList(newsEntity), pageable, 1);

        when(newsRepository.findAll(pageable)).thenReturn(newsEntities);
        when(newsEntityMapper.fromEntity(any())).thenReturn(news);

        Page<News> result = newsService.getAll(pageable);

        assertThat(result.getContent().size()).isEqualTo(1);
        assertThat(result.getContent().get(0)).isEqualTo(news);
    }

    @Test
    public void testGet() {
        when(newsRepository.findById(1L)).thenReturn(Optional.of(newsEntity));
        when(newsEntityMapper.fromEntity(newsEntity)).thenReturn(news);

        News result = newsService.get(1L);

        assertThat(result).isEqualTo(news);
    }

    @Test
    public void testRemove() {
        newsService.remove(1L);

        verify(newsRepository, times(1)).deleteById(1L);
    }

    @Test
    public void testSave() {
        when(newsEntityMapper.toEntity(news)).thenReturn(newsEntity);
        when(newsRepository.findById(1L)).thenReturn(Optional.ofNullable(newsEntity));

        newsService.save(news);

        verify(newsEntityMapper, times(1)).toEntity(news);
        verify(newsRepository, times(1)).save(any());
    }


    @Test
    public void testSend() {

        when(newsRepository.findById(1L)).thenReturn(Optional.of(newsEntity));

        newsService.send(1L);

        assertThat(newsEntity.getStatus()).isEqualTo(2);
        verify(newsRepository, times(1)).save(newsEntity);
    }

    @Test
    void testGetForSend() {

        when(userRepository.getAllByState("REGISTER_SUCCESS")).thenReturn(List.of(userEntity));
        when(newsRepository.findByStatus(2)).thenReturn(List.of(newsEntity));

        List<Message> messages = newsService.getForSend();

        assertEquals(1, messages.size());
        assertEquals(List.of(1231243543112L), messages.get(0).getUserIds());
        assertEquals("test test", messages.get(0).getText());
    }

}
