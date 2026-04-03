package ru.irlix.partners.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import ru.irlix.partners.bot.keyboard.impl.CVSendInlineKeyboardFactory;
import ru.irlix.partners.data.entity.SubscriptionEntity;
import ru.irlix.partners.data.entity.TechnologyEntity;
import ru.irlix.partners.data.entity.UserEntity;
import ru.irlix.partners.data.entity.VacancyEntity;
import ru.irlix.partners.data.repository.SubscriptionRepository;
import ru.irlix.partners.data.repository.TechnologyRepository;
import ru.irlix.partners.data.repository.UserRepository;
import ru.irlix.partners.data.repository.VacancyRepository;
import ru.irlix.partners.mapper.TechnologyEntityMapper;
import ru.irlix.partners.mapper.VacancyEntityMapper;
import ru.irlix.partners.model.Message;
import ru.irlix.partners.model.RegisterStateValue;
import ru.irlix.partners.model.Vacancy;
import ru.irlix.partners.service.VacancyService;

import javax.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class VacancyServiceImpl implements VacancyService {

    private final VacancyRepository vacancyRepository;

    private final VacancyEntityMapper vacancyMapper;

    private final TechnologyEntityMapper technologyEntityMapper;

    private final TechnologyRepository technologyRepository;

    private final UserRepository userRepository;

    private final SubscriptionRepository subscriptionRepository;

    private final CVSendInlineKeyboardFactory keyboardFactory;

    @Override
    public Page<Vacancy> getAll(Pageable pageable) {
        return vacancyRepository.findAll(pageable).map(vacancyMapper::fromEntity);
    }

    @Override
    public List<Vacancy> getAll() {
        return vacancyMapper.fromEntityList(Streamable.of(vacancyRepository.findAll()).toList());
    }

    @Override
    public List<Vacancy> getActual() {
        return vacancyMapper.fromEntityList(vacancyRepository.findAllByActual(true));
    }

    @Override
    public Vacancy get(Long id) {
        return vacancyMapper.fromEntity(vacancyRepository.findById(id).orElseThrow(EntityNotFoundException::new));
    }

    @Override
    public void remove(Long id) {
        setStatus(id, false);
    }

    @Override
    public void restore(Long id) {
        setStatus(id, true);
    }

    @Override
    public void save(Vacancy vacancy) {

        if (vacancy.getId() != null) {
            Vacancy oldValue = get(vacancy.getId());
            if (oldValue != null) {
                vacancy.setCreatedAt(oldValue.getCreatedAt());
            }
        }

        TechnologyEntity technology = technologyEntityMapper.toEntity(vacancy.getTechnology());
        TechnologyEntity existingTechnology = technologyRepository.findFirstByName(technology.getName());
        if (existingTechnology != null) {
            vacancy.setTechnology(technologyEntityMapper.fromEntity(existingTechnology));
        } else {
            technologyRepository.save(technology);
            vacancy.setTechnology(technologyEntityMapper.fromEntity(technology));
        }
        if (vacancy.getStatus() == null) {
            vacancy.setStatus(2);
        }
        vacancyRepository.save(vacancyMapper.toEntity(vacancy));
    }

    @Override
    public void create(Vacancy vacancy) {
        if (vacancy.getActual()) {
            vacancy.setStatus(2);
            save(vacancy);
        }
    }

    @Override
    public List<Vacancy> getActualByTechnologies(String technologyName) {
        return vacancyMapper.fromEntityList(
                vacancyRepository.findAllByTechnologyNameAndActual(technologyName, true)
        );
    }

    @Override
    public List<Vacancy> getActualByTechnologies(Long technologyId) {
        return vacancyMapper.fromEntityList(
                vacancyRepository.findAllByTechnologyIdAndActual(technologyId, true)
        );
    }

    @Override
    public boolean isTechnologyInActiveVacancy(Long technologyId) {
        return vacancyRepository.existsByTechnologyIdAndActualIsTrue(technologyId);
    }

    private void setStatus(Long id, Boolean value) {
        Optional<VacancyEntity> byId = vacancyRepository.findById(id);
        if (byId.isPresent()) {
            byId.get().setActual(value);
            vacancyRepository.save(byId.get());
        }
    }

    @Override
    public List<Message> getForSend() {
        return vacancyRepository.findByStatus(2).stream()
                .filter(Objects::nonNull)
                .peek(item -> {
                    item.setStatus(3);
                    vacancyRepository.save(item);
                })
                .map(vacancyEntity -> {
                    List<Long> user = userRepository.getAllByState(RegisterStateValue.REGISTER_SUCCESS.toString())
                            .stream()
                            .filter(userId -> {
                                Optional<SubscriptionEntity> subscription =
                                        subscriptionRepository.findByTechnologyIdAndUserId
                                                (vacancyEntity.getTechnology().getId(), userId.getId());

                                return (subscription.isPresent() && subscription.get().getActual());
                            })
                            .map(UserEntity::getTelegramId)
                            .filter(Objects::nonNull)
                            .toList();

                    InlineKeyboardMarkup keyboard = keyboardFactory.createKeyboard(vacancyEntity.getId());

                    return new Message(user,
                            "Появилась новая вакансия: " +
                                    "\n" + vacancyEntity.getTitle() +
                                    "\n" + vacancyEntity.getText(),
                            keyboard);

                })
                .toList();
    }

}
