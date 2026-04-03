package ru.irlix.partners.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;
import ru.irlix.partners.data.entity.NewsEntity;
import ru.irlix.partners.data.entity.UserEntity;
import ru.irlix.partners.data.repository.NewsRepository;
import ru.irlix.partners.data.repository.UserRepository;
import ru.irlix.partners.mapper.NewsEntityMapper;
import ru.irlix.partners.model.Message;
import ru.irlix.partners.model.News;
import ru.irlix.partners.model.RegisterStateValue;
import ru.irlix.partners.service.NewsService;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService {

    private final NewsEntityMapper newsMapper;
    private final NewsRepository newsRepository;

    private final UserRepository userRepository;

    @Override
    public Page<News> getAll(Pageable pageable) {
        return newsRepository.findAll(pageable).map(newsMapper::fromEntity);
    }

    @Override
    public List<News> getAll() {
        return newsMapper.fromEntityList(Streamable.of(newsRepository.findAll()).toList());
    }

    @Override
    public News get(Long id) {
        return newsMapper.fromEntity(newsRepository.findById(id).orElse(null));
    }

    @Override
    public void remove(Long id) {
        newsRepository.deleteById(id);
    }

    @Override
    public void save(News newItem) {
        if (newItem.getId() != null) {
            News oldValue = get(newItem.getId());
            if (oldValue != null) {
                newItem.setCreatedAt(oldValue.getCreatedAt());
                newItem.setPublishedAt(oldValue.getPublishedAt());
                newItem.setStatus(oldValue.getStatus());
            }
        } else {
            newItem.setStatus(1);
            newItem.setActual(true);
        }
        newsRepository.save(newsMapper.toEntity(newItem));
    }

    @Override
    public void send(Long id) {
        Optional<NewsEntity> newsEntity = newsRepository.findById(id);
        if (newsEntity.isPresent()) {
            newsEntity.get().setStatus(2);
            newsRepository.save(newsEntity.get());
        }
    }

    @Override
    public List<Message> getForSend() {

        List<Long> users =
                userRepository.getAllByState(RegisterStateValue.REGISTER_SUCCESS.toString()).stream()
                        .map(UserEntity::getTelegramId)
                        .filter(Objects::nonNull).toList();

        return newsRepository.findByStatus(2).stream()
                .filter(Objects::nonNull)
                .peek(item -> {
                    if (item != null) {
                        item.setStatus(3);
                        newsRepository.save(item);
                    }
                })
                .map(newsEntity -> new Message(users, newsEntity.getTitle() + " " + newsEntity.getText(), null))
                .toList();
    }

}
