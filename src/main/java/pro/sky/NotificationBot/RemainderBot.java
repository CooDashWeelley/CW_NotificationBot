package pro.sky.NotificationBot;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import pro.sky.NotificationBot.model.NotificationTask;
import pro.sky.NotificationBot.model.ValidateMessage;
import pro.sky.NotificationBot.repository.NotificationTaskRepository;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class RemainderBot extends TelegramLongPollingBot {

    private final Logger log = LoggerFactory.getLogger(RemainderBot.class);

    @Value("${telegramBot.token}")
    private String botToken;

    @Value("${telegramBot.username}")
    private String botUsername;

    private final ValidateMessage validateMessage;
    private final NotificationTaskRepository notificationTaskRepository;

    public RemainderBot(
            ValidateMessage validateMessage,
            NotificationTaskRepository notificationTaskRepository
    ) {
        this.validateMessage = validateMessage;
        this.notificationTaskRepository = notificationTaskRepository;
    }

    @Override
    public String getBotUsername() {
        return botUsername;
    }

    @Override
    public String getBotToken() {
        return botToken;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage()) {
            Message message = update.getMessage();
            String text = message.getText();
            Long chatId = message.getChatId();
            String userName = message.getFrom().getUserName();
            log.info("{} send {}", userName, text);

            sendMessage(chatId, buildResponse(message));

        }
    }

    @Scheduled(cron = "0 0/1 * * * *")
    public void checkingRemainder() {
        LocalDateTime start = LocalDateTime.now().withSecond(0).withNano(0);
        List<NotificationTask> executingList = notificationTaskRepository.getByDateTime(start);
//        executingList.forEach(e -> sendMessage(e.getChat_id(), e.getDescription()));
        executingList.forEach(e -> {
            e.setExecution(true);
            notificationTaskRepository.save(e);
            sendMessage(e.getChat_id(), e.getDescription());
        });

    }

    public String buildResponse(Message message) {
        String response;
        String userText = message.getText();
        String userName = message.getFrom().getUserName();
        validateMessage.getValidate(userText);
        if (userText.equals("/start")) {
            response = "Приветствую в напоминающем боте " + userName
                    + "\n Отправь напоминание в формате: \"" +
                    "день(00).месяц(00).год(0000)(пробел)час(00):минуты(00)(пробел)напоминание\"";
        } else if (userText.equals("/all_remainder")) {
            response = notificationTaskRepository.getByUsername(userName).toString();
        } else if (validateMessage.isValidate()) {
            notificationTaskRepository.save(new NotificationTask(
                    validateMessage.getDateTime(),
                    message.getChatId(),
                    userName,
                    validateMessage.getDescription()
            ));
            response = "Напоминание создано";
        } else {
            response = "Неверный формат напоминания";
        }
        return response;
    }

    public void sendMessage(Long chatId, String text) {
        SendMessage message = new SendMessage();
        message.setChatId(String.valueOf(chatId));
        message.setText(text);
        try {
            log.info("send message {} to {}", text, chatId);
            execute(message);
        } catch (TelegramApiException e) {
            log.error("error to sendMessage");
        }
    }

}
