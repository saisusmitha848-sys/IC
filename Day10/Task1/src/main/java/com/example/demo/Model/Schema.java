package com.example.demo.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity 
public class Schema {
      
@Id 
private int id;
@Column(length=100)
private String student_name;
@Column(length=100)
private String email;
@Column(length=15)
private String phone_number;
@Column(length=50)
private String department;
@Column()
private int year;
@Column()
private String admission_date;
@Column(length=20)
private String fee_status;
public int getId() {
    return id;
}
public void setId(int id) {
    this.id = id;
}
public String getStudent_name() {
    return student_name;
}
public void setStudent_name(String student_name) {
    this.student_name = student_name;
}
public String getEmail() {
    return email;
}
public void setEmail(String email) {
    this.email = email;
}
public String getPhone_number() {
    return phone_number;
}
public void setPhone_number(String phone_number) {
    this.phone_number = phone_number;
}
public String getDepartment() {
    return department;
}
public void setDepartment(String department) {
    this.department = department;
}
public int getYear() {
    return year;
}
public void setYear(int year) {
    this.year = year;
}
public String getAdmission_date() {
    return admission_date;
}
public void setAdmission_date(String admission_date) {
    this.admission_date = admission_date;
}
public String getFee_status() {
    return fee_status;
}
public void setFee_status(String fee_status) {
    this.fee_status = fee_status;
}

}
