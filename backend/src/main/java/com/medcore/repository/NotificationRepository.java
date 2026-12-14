package com.medcore.repository;
import com.medcore.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface NotificationRepository extends JpaRepository<Notification, Long> {

}
