package com.VM.Voting.DTOs;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto {
    private Long id;
    private String StudentName;
    private String StudentId;
    private String StudentEmail;
    private Timestamp StudentCreatedAt;
    private String StudentCreatedBy;
    private String ImageUrl;
    private boolean AppliedForCandidate;
    private String Session;
    private String Section;
    private String Course;
}
