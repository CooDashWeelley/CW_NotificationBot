package pro.sky.NotificationBot;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import pro.sky.NotificationBot.model.NotificationTask;
import pro.sky.NotificationBot.model.ValidateMessage;
import pro.sky.NotificationBot.repository.NotificationTaskRepository;

@Component
public class RemainderBot extends TelegramLongPollingBot {

    private final Logger log = LoggerFactory.getLogger(RemainderBot.class);

    @Value("${telegramBot.token}")
    private String botToken;

    @Value("${telegramBot.username}")
    private String botUsername;

    private final ValidateMessage validateMessage;
    private final NotificationTaskRepository  notificationTaskRepository;

    public  RemainderBot(
            ValidateMessage validateMessage,
            NotificationTaskRepository notificationTaskRepository
    )  {
        this.validateMessage = validateMessage;
        this.notificationTaskRepository =  notificationTaskRepository;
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
//        if (update.hasMessage())  {
//            Message message = update.getMessage();
//            String text = message.getText();
//            Long chatID = message.getChatId();
//            String userName = message.getFrom().getUserName();
//
//            if (message.isCommand()) {
//                switch  (text){
//                    case "/start" :
//
//                }
//            }
//        }
        if (update.hasMessage()) {
            Message message = update.getMessage();
            String text = message.getText();
            Long chatID = message.getChatId();
            String userName = message.getFrom().getUserName();

            log.info("{} send {}", userName, text);

            SendMessage response = new SendMessage();
            response.setChatId(chatID.toString());
            response.setText(buildResponse(message));

            try {
                execute(response);
                log.info("send {} to {}", response.getText(), userName);
            } catch (TelegramApiException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public String buildResponse(Message  message) {
        String response;
        String userText  =  message.getText();
        String userName =  message.getFrom().getUserName();
        validateMessage.getValidate(userText);
        if (userText.equals("/start")) {
            response = "Greeting " + userName
                    + "\n send remainder in format \"day.month.year hour(.or:)minute description\"";
        } else if (validateMessage.isValidate()){
            notificationTaskRepository.save(new NotificationTask(message));
            response = "remainder is created\n";
        } else {
            response = "incorrect format for  remainder ";
        }
        return response;
    }

    public void sendMessage (Long chatId, String text) {
        SendMessage message = new SendMessage();
        message.setChatId(String.valueOf(chatId));
        message.setText(text);
        try {
            execute(message);
        } catch (TelegramApiException e) {
            log.error("error to sendMessage");
        }
    }


}
