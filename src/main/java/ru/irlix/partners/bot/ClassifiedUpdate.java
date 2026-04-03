package ru.irlix.partners.bot;

import lombok.Getter;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.User;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

import static ru.irlix.partners.bot.constants.Const.SEND_DOCUMENT_CALLBACK_NAME;
import static ru.irlix.partners.bot.constants.Const.TEXT_COMMAND_NAME;

@Getter
public class ClassifiedUpdate {

    private final TelegramType telegramType;
    private final Long userId;
    private String name;

    public void setCommandName(String commandName) {
        this.commandName = commandName;
    }

    private String commandName;
    private final Update update;
    private final List<String> args;
    private String userName;
    private Integer messageId;

    public ClassifiedUpdate(Update update) {
        this.update = update;
        this.telegramType = handleTelegramType();
        this.userId = handleUserId();
        this.args = handleArgs();
        this.commandName = handleCommandName();
        this.messageId = handleMessageId();

    }

    private Integer handleMessageId() {
        if (telegramType.equals(TelegramType.CallBack)) {
            return update.getCallbackQuery().getMessage().getMessageId();
        } else {
            return update.getMessage().getMessageId();
        }
    }

    public String handleCommandName() {
        if (update.hasMessage()) {
            if (update.getMessage().hasText()) {
                if (update.getMessage().getText().startsWith("/")) {
                    return update.getMessage().getText().split(" ")[0];
                } else return TEXT_COMMAND_NAME;
            }
            if (update.getMessage().hasDocument()) {
                return SEND_DOCUMENT_CALLBACK_NAME;
            }
        }
        if (update.hasCallbackQuery()) {
            return update.getCallbackQuery().getData().split(" ")[0];
        }
        if (update.getMyChatMember() != null) {
            return update.getMyChatMember().getNewChatMember().getStatus();
        }
        return "";
    }

    private TelegramType handleTelegramType() {

        if (update.hasCallbackQuery())
            return TelegramType.CallBack;

        if (update.hasMessage()) {
            if (update.getMessage().hasText()) {
                if (update.getMessage().getText().startsWith("/"))
                    return TelegramType.Command;
                else
                    return TelegramType.Text;
            } else if (update.getMessage().hasSuccessfulPayment()) {
                return TelegramType.SuccessPayment;
            } else if (update.getMessage().hasPhoto())
                return TelegramType.Photo;
        } else if (update.hasPreCheckoutQuery()) {
            return TelegramType.PreCheckoutQuery;
        } else if (update.hasChatJoinRequest()) {
            return TelegramType.ChatJoinRequest;
        } else if (update.hasChannelPost()) {
            return TelegramType.ChannelPost;
        } else if (update.hasMyChatMember()) {
            return TelegramType.MyChatMember;
        }
        if (update.getMessage().hasDocument()) {
            return TelegramType.Attachment;
        }
        return TelegramType.Unknown;
    }

    private Long handleUserId() {
        if (telegramType == TelegramType.PreCheckoutQuery) {
            name = getNameByUser(update.getPreCheckoutQuery().getFrom());
            userName = update.getPreCheckoutQuery().getFrom().getUserName();
            return update.getPreCheckoutQuery().getFrom().getId();
        } else if (telegramType == TelegramType.ChatJoinRequest) {
            name = getNameByUser(update.getChatJoinRequest().getUser());
            userName = update.getChatJoinRequest().getUser().getUserName();
            return update.getChatJoinRequest().getUser().getId();
        } else if (telegramType == TelegramType.CallBack) {
            name = getNameByUser(update.getCallbackQuery().getFrom());
            userName = update.getCallbackQuery().getFrom().getUserName();
            return update.getCallbackQuery().getFrom().getId();
        } else if (telegramType == TelegramType.MyChatMember) {
            name = update.getMyChatMember().getChat().getTitle();
            userName = update.getMyChatMember().getChat().getUserName();
            return update.getMyChatMember().getFrom().getId();
        } else {
            name = getNameByUser(update.getMessage().getFrom());
            userName = update.getMessage().getFrom().getUserName();
            return update.getMessage().getFrom().getId();
        }
    }

    private List<String> handleArgs() {
        List<String> list = new LinkedList<>();

        if (telegramType == TelegramType.Command) {
            String[] args = getUpdate().getMessage().getText().split(" ");
            Collections.addAll(list, args);
            list.remove(0);

            return list;
        } else if (telegramType == TelegramType.Text) {
            list.add(getUpdate().getMessage().getText());

            return list;
        } else if (telegramType == TelegramType.CallBack) {
            String[] args = getUpdate().getCallbackQuery().getData().split(" ");
            Collections.addAll(list, args);
            list.remove(0);

            return list;
        }
        return new ArrayList<>();
    }

    private String getNameByUser(User user) {
        if (user.getIsBot())
            return "BOT";

        if (/*!user.getFirstName().isBlank() ||*/ !user.getFirstName().isEmpty())
            return user.getFirstName();

        if (/*!user.getUserName().isBlank() ||*/ !user.getUserName().isEmpty())
            return user.getUserName();

        return "noname";
    }

    public String getLog() {

        return "USER_ID : " + getUserId() +
                "\nUSER_NAME : " + getName() +
                "\nTYPE : " + getTelegramType() +
                "\nARGS : " + getArgs().toString() +
                "\nCOMMAND_NAME : " + getCommandName();
    }
}