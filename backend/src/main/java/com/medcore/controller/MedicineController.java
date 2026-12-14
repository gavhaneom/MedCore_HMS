package com.medcore.controller;
import com.medcore.model.Medicine;
import com.medcore.repository.MedicineRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/medicines")
public class MedicineController {
  private final MedicineRepository repo;
  public MedicineController(MedicineRepository repo){this.repo=repo;}
  @GetMapping public List<Medicine> all(){return repo.findAll();}
  @GetMapping("/{id}") public Medicine one(@PathVariable Long id){return repo.findById(id).orElseThrow();}
  @PostMapping public Medicine create(@RequestBody Medicine item){return repo.save(item);}
  @PutMapping("/{id}") public Medicine update(@PathVariable Long id,@RequestBody Medicine item){item.getClass(); return repo.save(item);}
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repo.deleteById(id);}
}
