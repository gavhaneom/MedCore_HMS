package com.medcore.controller;
import com.medcore.model.Prescription;
import com.medcore.repository.PrescriptionRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/prescriptions")
public class PrescriptionController {
  private final PrescriptionRepository repo;
  public PrescriptionController(PrescriptionRepository repo){this.repo=repo;}
  @GetMapping public List<Prescription> all(){return repo.findAll();}
  @GetMapping("/{id}") public Prescription one(@PathVariable Long id){return repo.findById(id).orElseThrow();}
  @PostMapping public Prescription create(@RequestBody Prescription item){return repo.save(item);}
  @PutMapping("/{id}") public Prescription update(@PathVariable Long id,@RequestBody Prescription item){item.getClass(); return repo.save(item);}
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repo.deleteById(id);}
}
