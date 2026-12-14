package com.medcore.model;
   import jakarta.persistence.*;
   @Entity
   public class Invoice {
     @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
     private Long hospitalId=1L;
      private Long patientId;
private Long appointmentId;
private String description;
private Double amount;
private String status;
private String paymentMethod;
     public Long getId(){return id;}
     public Long getHospitalId(){return hospitalId;} public void setHospitalId(Long v){hospitalId=v;}
      public Long getPatientId(){return patientId;} public void setPatientId(Long v){patientId=v;}
public Long getAppointmentId(){return appointmentId;} public void setAppointmentId(Long v){appointmentId=v;}
public String getDescription(){return description;} public void setDescription(String v){description=v;}
public Double getAmount(){return amount;} public void setAmount(Double v){amount=v;}
public String getStatus(){return status;} public void setStatus(String v){status=v;}
public String getPaymentMethod(){return paymentMethod;} public void setPaymentMethod(String v){paymentMethod=v;}
   }
