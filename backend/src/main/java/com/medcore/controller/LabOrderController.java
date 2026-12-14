package com.medcore.controller;
import com.medcore.model.LabOrder;
import com.medcore.repository.LabOrderRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/lab-orders")
public class LabOrderController {
  private final LabOrderRepository repo;
  public LabOrderController(LabOrderRepository repo){this.repo=repo;}
  @GetMapping public List<LabOrder> all(){return repo.findAll();}
  @GetMapping("/{id}") public LabOrder one(@PathVariable Long id){return repo.findById(id).orElseThrow();}
  @PostMapping public LabOrder create(@RequestBody LabOrder item){return repo.save(item);}
  @PutMapping("/{id}") public LabOrder update(@PathVariable Long id,@RequestBody LabOrder item){item.getClass(); return repo.save(item);}
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repo.deleteById(id);}
}
