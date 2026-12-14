package com.medcore.model;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Patient {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String fullName;
 private String email; private String phone; private String gender;
 private LocalDate dateOfBirth; private String bloodGroup; private String address;
 private Long hospitalId=1L; private LocalDateTime createdAt=LocalDateTime.now();
 private LocalDateTime deletedAt;
 public Long getId(){return id;} public String getFullName(){return fullName;} public void setFullName(String v){fullName=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
 public String getGender(){return gender;} public void setGender(String v){gender=v;}
 public LocalDate getDateOfBirth(){return dateOfBirth;} public void setDateOfBirth(LocalDate v){dateOfBirth=v;}
 public String getBloodGroup(){return bloodGroup;} public void setBloodGroup(String v){bloodGroup=v;}
 public String getAddress(){return address;} public void setAddress(String v){address=v;}
 public Long getHospitalId(){return hospitalId;} public void setHospitalId(Long v){hospitalId=v;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}
