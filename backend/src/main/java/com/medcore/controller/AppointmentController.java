package com.medcore.controller;
import com.medcore.model.Appointment;
import com.medcore.repository.AppointmentRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/appointments")
public class AppointmentController {
  private final AppointmentRepository repo;
  public AppointmentController(AppointmentRepository repo){this.repo=repo;}
  @GetMapping public List<Appointment> all(){return repo.findAll();}
  @GetMapping("/{id}") public Appointment one(@PathVariable Long id){return repo.findById(id).orElseThrow();}
  @PostMapping public Appointment create(@RequestBody Appointment item){return repo.save(item);}
  @PutMapping("/{id}") public Appointment update(@PathVariable Long id,@RequestBody Appointment item){item.getClass(); return repo.save(item);}
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repo.deleteById(id);}
}
