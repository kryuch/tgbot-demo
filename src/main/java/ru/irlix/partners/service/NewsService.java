package ru.irlix.partners.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.util.Pair;
import ru.irlix.partners.model.Message;
import ru.irlix.partners.model.News;

import java.util.List;

public interface NewsService {
    List<News> getAll();

    Page<News> getAll(Pageable pageable);

    News get(Long id);

    void remove(Long id);

    void save(News newItem);

    void send(Long id);

    List <Message> getForSend();
}
