package com.medcore.model;
import jakarta.persistence.*;
@Entity
public class Doctor {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String fullName; private String email; private String phone;
 private String specialization; private String department; private String qualification;
 private Integer experienceYears; private Double consultationFee; private Long hospitalId=1L;
 public Long getId(){return id;} public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
 public String getSpecialization(){return specialization;} public void setSpecialization(String v){specialization=v;}
 public String getDepartment(){return department;} public void setDepartment(String v){department=v;}
 public String getQualification(){return qualification;} public void setQualification(String v){qualification=v;}
 public Integer getExperienceYears(){return experienceYears;} public void setExperienceYears(Integer v){experienceYears=v;}
 public Double getConsultationFee(){return consultationFee;} public void setConsultationFee(Double v){consultationFee=v;}
 public Long getHospitalId(){return hospitalId;} public void setHospitalId(Long v){hospitalId=v;}
}
