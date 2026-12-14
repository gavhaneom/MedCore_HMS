package com.medcore.controller;
import com.medcore.model.Invoice;
import com.medcore.repository.InvoiceRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/invoices")
public class InvoiceController {
  private final InvoiceRepository repo;
  public InvoiceController(InvoiceRepository repo){this.repo=repo;}
  @GetMapping public List<Invoice> all(){return repo.findAll();}
  @GetMapping("/{id}") public Invoice one(@PathVariable Long id){return repo.findById(id).orElseThrow();}
  @PostMapping public Invoice create(@RequestBody Invoice item){return repo.save(item);}
  @PutMapping("/{id}") public Invoice update(@PathVariable Long id,@RequestBody Invoice item){item.getClass(); return repo.save(item);}
  @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repo.deleteById(id);}
}
