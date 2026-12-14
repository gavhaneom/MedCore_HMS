package com.medcore.controller;
import com.medcore.model.Patient;
import com.medcore.repository.PatientRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/patients")
public class PatientController {
  private final PatientRepository repo;
  public PatientController(PatientRepository repo){this.repo=repo;}
  @GetMapping public List<Patient> all(){return repo.findAll();}
  @GetMapping("/{id}") public Patient one(@PathVariable Long id){return repo.findById(id).orElseThrow();}
  @PostMapping public Patient create(@RequestBody Patient item){return repo.save(item);}
  @PutMapping("/{id}") public Patient update(@PathVariable Long id,@RequestBody Patient item){item.getClass(); return repo.save(item);}
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repo.deleteById(id);}
}
