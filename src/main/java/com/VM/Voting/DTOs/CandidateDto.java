package com.VM.Voting.DTOs;

import com.VM.Voting.Entities.PostEnum;
import jakarta.websocket.server.ServerEndpoint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CandidateDto {
    private Long id;
    private String CandidateName;
    private String Manifesto;
    private PostEnum Post;
    private boolean IsApproved;
    private String CandidateId;
    private Timestamp CreatedAt;
    private String session;
    private String section;
    private String course;
    private boolean isWinner;
//    Session,Section,Course
}
