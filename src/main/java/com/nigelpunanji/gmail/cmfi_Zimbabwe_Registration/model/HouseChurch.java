package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model;

import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.enums.Level;
import jakarta.persistence.*;
import jdk.jfr.Timestamp;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name="house_churches")
public class HouseChurch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String age;
    private String gender;
    private String address;
    private LocalDateTime date;
    private String houseChurch;
    private String phoneNumber;
    private String email;
    private String locality;
    private String status;
    private Level level;

    @PrePersist
    protected void onCreate() {
        this.date = LocalDateTime.now();
    }

    public void saveHouseChurch(HouseChurch houseChurch) {

    }
}
