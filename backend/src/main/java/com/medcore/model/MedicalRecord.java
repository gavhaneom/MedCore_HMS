package com.medcore.model;
   import jakarta.persistence.*;
   @Entity
   public class MedicalRecord {
     @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
     private Long hospitalId=1L;
      private Long patientId;
private Long doctorId;
private Long appointmentId;
private String chiefComplaint;
private String diagnosis;
private String treatmentPlan;
private String vitals;
private String notes;
     public Long getId(){return id;}
     public Long getHospitalId(){return hospitalId;} public void setHospitalId(Long v){hospitalId=v;}
      public Long getPatientId(){return patientId;} public void setPatientId(Long v){patientId=v;}
public Long getDoctorId(){return doctorId;} public void setDoctorId(Long v){doctorId=v;}
public Long getAppointmentId(){return appointmentId;} public void setAppointmentId(Long v){appointmentId=v;}
public String getChiefComplaint(){return chiefComplaint;} public void setChiefComplaint(String v){chiefComplaint=v;}
public String getDiagnosis(){return diagnosis;} public void setDiagnosis(String v){diagnosis=v;}
public String getTreatmentPlan(){return treatmentPlan;} public void setTreatmentPlan(String v){treatmentPlan=v;}
public String getVitals(){return vitals;} public void setVitals(String v){vitals=v;}
public String getNotes(){return notes;} public void setNotes(String v){notes=v;}
   }
