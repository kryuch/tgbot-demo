package ru.irlix.partners.service;

import ru.irlix.partners.model.Subscription;
import ru.irlix.partners.model.User;

import java.util.List;

public interface SubscriptionService {

    void save(Subscription subscription);

    List<Subscription> getAll(User user);

    Subscription get(Long technologyId, Long userId);

}
