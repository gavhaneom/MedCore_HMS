package com.medcore.controller;
import com.medcore.model.Doctor;
import com.medcore.repository.DoctorRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/doctors")
public class DoctorController {
  private final DoctorRepository repo;
  public DoctorController(DoctorRepository repo){this.repo=repo;}
  @GetMapping public List<Doctor> all(){return repo.findAll();}
  @GetMapping("/{id}") public Doctor one(@PathVariable Long id){return repo.findById(id).orElseThrow();}
  @PostMapping public Doctor create(@RequestBody Doctor item){return repo.save(item);}
  @PutMapping("/{id}") public Doctor update(@PathVariable Long id,@RequestBody Doctor item){item.getClass(); return repo.save(item);}
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repo.deleteById(id);}
}
