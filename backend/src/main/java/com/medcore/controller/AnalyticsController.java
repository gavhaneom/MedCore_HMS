package com.medcore.controller;
import com.medcore.repository.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/analytics")
public class AnalyticsController {
 private final PatientRepository patients; private final DoctorRepository doctors; private final AppointmentRepository appointments;
 private final InvoiceRepository invoices;
 public AnalyticsController(PatientRepository p,DoctorRepository d,AppointmentRepository a,InvoiceRepository i){patients=p;doctors=d;appointments=a;invoices=i;}
 @GetMapping("/summary") public Map<String,Long> summary(){
  return Map.of("patients",patients.count(),"doctors",doctors.count(),"appointments",appointments.count(),"invoices",invoices.count());
 }
}
