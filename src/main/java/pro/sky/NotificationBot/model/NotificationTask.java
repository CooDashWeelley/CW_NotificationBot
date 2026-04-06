package pro.sky.NotificationBot.model;

import jakarta.persistence.*;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import pro.sky.NotificationBot.repository.NotificationTaskRepository;

@Entity
public class NotificationTask {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_notification")
    private Long id_notification;

    private final String date;
    private final String time;
    private final String description;
    private final String chat_id;
    private final String username;
    private boolean execution;

    public NotificationTask(Message message) {
        String[] arrayOfData = message.getText().split(" ", 3);
        this.date = arrayOfData[0];
        this.time = arrayOfData[1];
        this.chat_id = message.getChatId().toString();
        this.username = message.getChat().getUserName();
        this.description = arrayOfData[2];
        this.execution = false;
    }

//    public NotificationTask (String date,  String time, String  description) {
//        this.date = arrayOfData[0];
//        this.time = arrayOfData[1];
//        this.chat_id = message.getChatId().toString();
//        this.username = message.getChat().getUserName();
//        this.description = arrayOfData[2];
//        this.execution = false;
//    }
}
