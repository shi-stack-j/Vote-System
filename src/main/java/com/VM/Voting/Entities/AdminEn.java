package com.VM.Voting.Entities;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AdminEn {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    This is the uniques of For each Admin
    private Long Id;
    @Column(unique = true,nullable = false)
//    This is the UserName of the Admin Unique
    private String adminName;
    @Column(unique = true,nullable = false)
    @Email
//    This is the Email of the admin should be unique
    private String adminEmail;
    @Column(nullable = false)
//    This is the Password for the Admin
    private String password;
    private final String role="ADMIN";
//    This is the Set of the Students Created By the Admin
    @OneToMany(mappedBy = "createdBy",cascade = CascadeType.ALL,orphanRemoval = true)
    private Set<UserEn> studentsCreated=new HashSet<>();
//    This is the Date When admin is created
    private final Timestamp createdAt=Timestamp.from(Instant.now());

    @OneToMany(mappedBy = "createdBy",orphanRemoval = true,cascade = CascadeType.ALL)
    private List<ElectionTimerEn> electionsCreated=new ArrayList<>();


}

