package com.medcore.model;
   import jakarta.persistence.*;
   @Entity
   public class Notification {
     @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
     private Long hospitalId=1L;
      private Long userId;
private String title;
private String message;
private Boolean readFlag;
     public Long getId(){return id;}
     public Long getHospitalId(){return hospitalId;} public void setHospitalId(Long v){hospitalId=v;}
      public Long getUserId(){return userId;} public void setUserId(Long v){userId=v;}
public String getTitle(){return title;} public void setTitle(String v){title=v;}
public String getMessage(){return message;} public void setMessage(String v){message=v;}
public Boolean getReadFlag(){return readFlag;} public void setReadFlag(Boolean v){readFlag=v;}
   }
