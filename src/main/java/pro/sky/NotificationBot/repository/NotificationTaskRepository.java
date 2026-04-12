package pro.sky.NotificationBot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pro.sky.NotificationBot.model.NotificationTask;

import java.time.LocalDateTime;
import java.util.List;

public interface NotificationTaskRepository extends JpaRepository<NotificationTask, Long> {

    List<NotificationTask> getByUsername(String userName);

    @Query(value = "select * from notification_task nt where nt.date_time = :start and nt.execution = false", nativeQuery = true)
    List<NotificationTask> getByDateTime(@Param("start") LocalDateTime start);
}
