package com.medcore.repository;
import com.medcore.model.LabOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface LabOrderRepository extends JpaRepository<LabOrder, Long> {

}
