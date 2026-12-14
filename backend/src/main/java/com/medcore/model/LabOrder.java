package com.medcore.model;
   import jakarta.persistence.*;
   @Entity
   public class LabOrder {
     @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
     private Long hospitalId=1L;
      private Long patientId;
private Long doctorId;
private String testName;
private String result;
private String status;
     public Long getId(){return id;}
     public Long getHospitalId(){return hospitalId;} public void setHospitalId(Long v){hospitalId=v;}
      public Long getPatientId(){return patientId;} public void setPatientId(Long v){patientId=v;}
public Long getDoctorId(){return doctorId;} public void setDoctorId(Long v){doctorId=v;}
public String getTestName(){return testName;} public void setTestName(String v){testName=v;}
public String getResult(){return result;} public void setResult(String v){result=v;}
public String getStatus(){return status;} public void setStatus(String v){status=v;}
   }
