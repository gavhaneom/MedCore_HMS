package com.medcore.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(uniqueConstraints=@UniqueConstraint(columnNames={"doctorId","appointmentTime"}))
public class Appointment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private Long patientId; private Long doctorId; private Long hospitalId=1L;
 private LocalDateTime appointmentTime; private String reason;
 private String status="PENDING"; private String type="REGULAR";
 public Long getId(){return id;} public Long getPatientId(){return patientId;} public void setPatientId(Long v){patientId=v;}
 public Long getDoctorId(){return doctorId;} public void setDoctorId(Long v){doctorId=v;}
 public Long getHospitalId(){return hospitalId;} public void setHospitalId(Long v){hospitalId=v;}
 public LocalDateTime getAppointmentTime(){return appointmentTime;} public void setAppointmentTime(LocalDateTime v){appointmentTime=v;}
 public String getReason(){return reason;} public void setReason(String v){reason=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public String getType(){return type;} public void setType(String v){type=v;}
}
