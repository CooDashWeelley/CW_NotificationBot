package pro.sky.NotificationBot.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;

@Entity
public class NotificationTask {
    @Id
    @GeneratedValue
    private Long id_notification;

    private final String date;
    private final String time;
    private final String description;
    private final String chat_id;
    private final String username;
    private boolean execution;

    public NotificationTask(Update update) {
        Message message = update.getMessage();
        String[] arrayOfData = message.getText().split(" ", 3);
        this.date = arrayOfData[0];
        this.time = arrayOfData[1];
        this.chat_id = message.getChatId().toString();
        this.username = message.getChat().getUserName();
        this.description = arrayOfData[2];
        this.execution = false;
    }
}
