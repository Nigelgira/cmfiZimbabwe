package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model;

import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.enums.Level;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "personal_details")
public class People {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String age;
    private String gender;
    private String address;
    private String phoneNumber;
    private String email;
    private String locality;
    private String school;
    private String status;
    private Level level;

}
