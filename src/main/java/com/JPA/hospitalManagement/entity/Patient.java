package com.JPA.hospitalManagement.entity;

import com.JPA.hospitalManagement.entity.enumSupport.BloodGroup;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

import static jakarta.persistence.EnumType.ORDINAL;

@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Data
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(unique = true)
    private String name;

    private LocalDateTime dob;

    @Column(nullable = false,unique = true)
    private String email;

    private String gender;

    @Enumerated(EnumType.STRING)  //takes input only from the particular values in the BloodGroup class
    private BloodGroup bloodGroup;
}
