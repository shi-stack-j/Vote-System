package com.VM.Voting.DTOs;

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
public class VoteDto {
    private String VoterName;
    private String CandidateName;
    private PostEnum Post;
    private Timestamp VotedAt;
}
