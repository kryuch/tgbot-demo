package ru.irlix.partners.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;

import java.util.List;

@RequiredArgsConstructor
@Getter
public class Message {

    private final List<Long> userIds;

    private final String text;

    private final InlineKeyboardMarkup inlineKeyboardMarkup;

}
