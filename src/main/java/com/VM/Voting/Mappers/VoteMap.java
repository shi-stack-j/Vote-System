package com.VM.Voting.Mappers;

import com.VM.Voting.DTOs.VoteDto;
import com.VM.Voting.Entities.VoteEn;

public class VoteMap {
    public static VoteDto EntityToDto(VoteEn voteEn){
        VoteDto voteDto=new VoteDto();
        voteDto.setVotedAt(voteEn.getVotedAt());
        voteDto.setPost(voteEn.getVotedForPost());
        voteDto.setCandidateName(voteEn.getCandidateId().getCandidateName());
        voteDto.setVoterName(voteEn.getVoterId().getStudentName());
        return voteDto;
    }
}
