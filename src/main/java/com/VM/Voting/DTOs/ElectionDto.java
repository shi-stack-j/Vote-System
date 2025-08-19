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
public class ElectionDto {
    private String createdBy;
    private Timestamp createdAt;
    private String session;
    private String course;
    private String post;
    private boolean liveStatus;
    private Long electionId;
}
