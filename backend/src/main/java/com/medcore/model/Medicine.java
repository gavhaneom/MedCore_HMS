package com.medcore.model;
   import jakarta.persistence.*;
   @Entity
   public class Medicine {
     @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
     private Long hospitalId=1L;
      private String name;
private String batchNumber;
private Integer quantity;
private Integer reorderLevel;
private java.time.LocalDate expiryDate;
private Double unitPrice;
     public Long getId(){return id;}
     public Long getHospitalId(){return hospitalId;} public void setHospitalId(Long v){hospitalId=v;}
      public String getName(){return name;} public void setName(String v){name=v;}
public String getBatchNumber(){return batchNumber;} public void setBatchNumber(String v){batchNumber=v;}
public Integer getQuantity(){return quantity;} public void setQuantity(Integer v){quantity=v;}
public Integer getReorderLevel(){return reorderLevel;} public void setReorderLevel(Integer v){reorderLevel=v;}
public java.time.LocalDate getExpiryDate(){return expiryDate;} public void setExpiryDate(java.time.LocalDate v){expiryDate=v;}
public Double getUnitPrice(){return unitPrice;} public void setUnitPrice(Double v){unitPrice=v;}
   }
