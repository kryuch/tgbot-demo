package ru.irlix.partners.shedule;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import ru.irlix.partners.bot.BotComponent;
import ru.irlix.partners.data.entity.UserEntity;
import ru.irlix.partners.data.repository.LogRepository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ComeBackService {

    private final BotComponent botComponent;
    private final LogRepository logRepository;

    //@Scheduled(cron = "${cron.expression.comeback}")
    public void sendMessageForListUser() {
        List<UserEntity> userStatistic = logRepository.findAllByUpdatedAtAfter(LocalDateTime.now().minusDays(14));
        if (userStatistic != null && !userStatistic.isEmpty()) {
            List<SendMessage> messages = new ArrayList<>();
            for (UserEntity user : userStatistic) {
                SendMessage newsMessage = new SendMessage();
                newsMessage.setText("У нас появилось много нового, стоит посмотреть изменения!");
                newsMessage.setChatId(user.getTelegramId());
                messages.add(newsMessage);
            }
            botComponent.sendComeBackMessage(messages);
        }
    }
}
