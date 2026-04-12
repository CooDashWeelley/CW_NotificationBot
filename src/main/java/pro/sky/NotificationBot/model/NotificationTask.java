package pro.sky.NotificationBot.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

@Entity
public class NotificationTask {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_notification")
    private Long idNotification;

    @Column(name = "date_time")
    private LocalDateTime dateTime;

    private String description;
    private Long chat_id;
    private String username;
    private boolean execution;

    public NotificationTask() {
    }

    public NotificationTask(String dateTime, Long chatId, String username, String description) {
        this.dateTime = LocalDateTime.parse(
                dateTime,
                DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")
        );
        this.chat_id = chatId;
        this.username = username;
        this.description = description;
        this.execution = false;
    }

    public Long getIdNotification() {
        return idNotification;
    }

    public void setIdNotification(Long idNotification) {
        this.idNotification = idNotification;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = LocalDateTime.parse(
                dateTime,
                DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm")
        );
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getChat_id() {
        return chat_id;
    }

    public String getUsername() {
        return username;
    }

    public boolean isExecution() {
        return execution;
    }

    public void setExecution(boolean execution) {
        this.execution = execution;
    }

    public void setChat_id(Long chat_id) {
        this.chat_id = chat_id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        NotificationTask that = (NotificationTask) o;
        return execution == that.execution &&
                Objects.equals(idNotification, that.idNotification) &&
                Objects.equals(dateTime, that.dateTime) &&
                Objects.equals(description, that.description) &&
                Objects.equals(chat_id, that.chat_id) &&
                Objects.equals(username, that.username);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idNotification, dateTime, description, chat_id, username, execution);
    }

    @Override
    public String toString() {
        return "NotificationTask{" +
                "\nidNotification=" + idNotification +
                ", \ndateTime=" + dateTime +
                ", \ndescription='" + description + '\'' +
                ", \nchat_id=" + chat_id +
                ", \nusername='" + username + '\'' +
                ", \nexecution=" + execution +
                '}';
    }
}
