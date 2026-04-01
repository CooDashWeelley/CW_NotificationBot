package pro.sky.NotificationBot;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Component
public class RemainderBot extends TelegramLongPollingBot {

    @Value("${telegramBot.token}")
    private String botToken;

    @Value("${telegramBot.username}")
    private String botUsername;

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
            Long chatID = message.getChatId();
            String userName = message.getFrom().getUserName();

            System.out.println(userName + " send " + text);

            SendMessage response = new SendMessage();
            response.setChatId(chatID.toString());
            response.setText(buildResponse(text, userName));

            try {
                execute(response);
                System.out.println("send response to " + userName);
            } catch (TelegramApiException e) {
                throw new RuntimeException(e);
            }
        }

    }

    public String buildResponse(String userText, String userName) {
        String response;
        if (userText.equals("/start")) {
            response = "Greeting " + userName;
        } else {
            response = "you write " + userText;
        }
        return response;
    }
}
