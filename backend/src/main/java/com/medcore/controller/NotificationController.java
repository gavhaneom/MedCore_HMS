package com.medcore.controller;
import com.medcore.model.Notification;
import com.medcore.repository.NotificationRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/notifications")
public class NotificationController {
  private final NotificationRepository repo;
  public NotificationController(NotificationRepository repo){this.repo=repo;}
  @GetMapping public List<Notification> all(){return repo.findAll();}
  @GetMapping("/{id}") public Notification one(@PathVariable Long id){return repo.findById(id).orElseThrow();}
  @PostMapping public Notification create(@RequestBody Notification item){return repo.save(item);}
  @PutMapping("/{id}") public Notification update(@PathVariable Long id,@RequestBody Notification item){item.getClass(); return repo.save(item);}
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repo.deleteById(id);}
}
