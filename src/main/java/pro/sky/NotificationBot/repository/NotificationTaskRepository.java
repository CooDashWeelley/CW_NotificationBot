package pro.sky.NotificationBot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pro.sky.NotificationBot.model.NotificationTask;

public interface NotificationTaskRepository extends JpaRepository<NotificationTask, Long> {
}
