package pro.sky.NotificationBot.model;

import jakarta.persistence.*;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import pro.sky.NotificationBot.repository.NotificationTaskRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Entity
public class NotificationTask {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_notification")
    private Long id_notification;

    @Column(name = "date_time")
    private final LocalDateTime dateTime;

    private final String date;
    private final String time;
    private final String description;
    private final String chat_id;
    private final String username;
    private boolean execution;

    private final ValidateMessage  validateMessage = new ValidateMessage();

    public NotificationTask(Message message) {
        String[] arrayOfData = message.getText().split(" ", 3);
        this.dateTime = LocalDateTime.parse(validateMessage.getDateTime(), DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"));
        this.date = arrayOfData[0];
        this.time = arrayOfData[1];
        this.chat_id = message.getChatId().toString();
        this.username = message.getChat().getUserName();
        this.description = arrayOfData[2];
        this.execution = false;
    }

}
