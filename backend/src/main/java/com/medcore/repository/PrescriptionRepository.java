package com.medcore.repository;
import com.medcore.model.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {

}
