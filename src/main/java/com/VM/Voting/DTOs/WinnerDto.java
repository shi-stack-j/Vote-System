package com.VM.Voting.DTOs;

import com.VM.Voting.Entities.CandidateEn;
import com.VM.Voting.Entities.PostEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WinnerDto {
    private String session;
    private String section;
    private String course;
    private Timestamp createdAt;
    private String studentName;
    private String studentId;
    private String post;
}
