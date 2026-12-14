package com.medcore.model;
   import jakarta.persistence.*;
   @Entity
   public class Prescription {
     @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
     private Long hospitalId=1L;
      private Long patientId;
private Long doctorId;
private String medicineName;
private String dosage;
private String frequency;
private String duration;
private String instructions;
private String status;
     public Long getId(){return id;}
     public Long getHospitalId(){return hospitalId;} public void setHospitalId(Long v){hospitalId=v;}
      public Long getPatientId(){return patientId;} public void setPatientId(Long v){patientId=v;}
public Long getDoctorId(){return doctorId;} public void setDoctorId(Long v){doctorId=v;}
public String getMedicineName(){return medicineName;} public void setMedicineName(String v){medicineName=v;}
public String getDosage(){return dosage;} public void setDosage(String v){dosage=v;}
public String getFrequency(){return frequency;} public void setFrequency(String v){frequency=v;}
public String getDuration(){return duration;} public void setDuration(String v){duration=v;}
public String getInstructions(){return instructions;} public void setInstructions(String v){instructions=v;}
public String getStatus(){return status;} public void setStatus(String v){status=v;}
   }
