package com.medcore.repository;
import com.medcore.model.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

}
