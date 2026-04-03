package ru.irlix.partners.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ru.irlix.partners.data.entity.SubscriptionEntity;
import ru.irlix.partners.data.entity.TechnologyEntity;
import ru.irlix.partners.data.entity.UserEntity;
import ru.irlix.partners.data.repository.SubscriptionRepository;
import ru.irlix.partners.mapper.SubscribeEntityMapper;
import ru.irlix.partners.model.Subscription;
import ru.irlix.partners.model.Technology;
import ru.irlix.partners.model.User;
import ru.irlix.partners.service.SubscriptionService;
import ru.irlix.partners.service.TechnologyService;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class SubscriptionServiceImpl implements SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final SubscribeEntityMapper subscribeEntityMapper;
    private final TechnologyService technologyService;


    @Override
    public void save(Subscription subscription) {

        Optional<SubscriptionEntity> subscriptionEntity = subscriptionRepository.findById(subscription.getId());

        if (subscriptionEntity.isPresent()) {

            subscriptionEntity.get().setActual(!subscriptionEntity.get().getActual());

            subscriptionRepository.save(subscriptionEntity.get());
        }

    }

    @Override
    public List<Subscription> getAll(User user) {
        List<Technology> technologies = technologyService.getAll();

        if (technologies.isEmpty()) {
            return Collections.emptyList();
        }

        List<SubscriptionEntity> subscriptions = subscriptionRepository.findAllByUserId(user.getId());

        Map<Long, SubscriptionEntity> subscriptionMap = subscriptions.stream()
                .collect(Collectors.toMap(subscription -> subscription.getTechnology().getId(), Function.identity()));

        List<SubscriptionEntity> updatedSubscriptions = new ArrayList<>();

        for (Technology technology : technologies) {
            Long technologyId = technology.getId();

            if (subscriptionMap.containsKey(technologyId)) {
                updatedSubscriptions.add(subscriptionMap.get(technologyId));
            } else {
                SubscriptionEntity subscriptionEntity = new SubscriptionEntity();

                UserEntity userEntity = new UserEntity();
                userEntity.setId(user.getId());
                userEntity.setUsername(user.getUsername());
                userEntity.setFirstname(user.getFirstname());

                TechnologyEntity technologyEntity = new TechnologyEntity();
                technologyEntity.setId(technology.getId());
                technologyEntity.setName(technology.getName());

                subscriptionEntity.setUser(userEntity);
                subscriptionEntity.setTechnology(technologyEntity);

                updatedSubscriptions.add(subscriptionEntity);
            }
        }

        updatedSubscriptions = updatedSubscriptions.stream()
                .peek(subscriptionRepository::save)
                .collect(Collectors.toList());

        return subscribeEntityMapper.fromEntityList(updatedSubscriptions);
    }

    @Override
    public Subscription get(Long technologyId, Long userId) {

        Optional<SubscriptionEntity> optionalSubscription = subscriptionRepository.findByTechnologyIdAndUserId(technologyId, userId);

        if (optionalSubscription.isPresent()) {

            return subscribeEntityMapper.fromEntity(optionalSubscription.get());

        } else {
            SubscriptionEntity subscriptionEntity = new SubscriptionEntity();

            UserEntity userEntity = new UserEntity();
            userEntity.setId(userId);

            TechnologyEntity technologyEntity = new TechnologyEntity();
            technologyEntity.setId(technologyId);

            subscriptionEntity.setUser(userEntity);
            subscriptionEntity.setTechnology(technologyEntity);

            return subscribeEntityMapper.fromEntity(subscriptionEntity);
        }
    }
}
