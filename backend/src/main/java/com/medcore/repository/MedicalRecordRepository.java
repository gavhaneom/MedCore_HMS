package com.medcore.repository;
import com.medcore.model.MedicalRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {

}
