package com.ems.Entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name="employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "emp_Id")
    private Long id;
    @Column(name="first_name")
    private String firstName;
    @Column(name = "last_name")
    private  String lastName;
    @Column(name = "email_id" , unique = true,nullable = false )
    private String email;
    @Column(name = "emp_phone")
    private Long phone;
    @Column(name = "emp_fee")
    private Float fee;


}
