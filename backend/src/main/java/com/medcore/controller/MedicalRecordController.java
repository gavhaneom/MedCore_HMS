package com.medcore.controller;
import com.medcore.model.MedicalRecord;
import com.medcore.repository.MedicalRecordRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/medical-records")
public class MedicalRecordController {
  private final MedicalRecordRepository repo;
  public MedicalRecordController(MedicalRecordRepository repo){this.repo=repo;}
  @GetMapping public List<MedicalRecord> all(){return repo.findAll();}
  @GetMapping("/{id}") public MedicalRecord one(@PathVariable Long id){return repo.findById(id).orElseThrow();}
  @PostMapping public MedicalRecord create(@RequestBody MedicalRecord item){return repo.save(item);}
  @PutMapping("/{id}") public MedicalRecord update(@PathVariable Long id,@RequestBody MedicalRecord item){item.getClass(); return repo.save(item);}
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repo.deleteById(id);}
}
