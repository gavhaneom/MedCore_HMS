package com.medcore.repository;
import com.medcore.model.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface MedicineRepository extends JpaRepository<Medicine, Long> {

}
