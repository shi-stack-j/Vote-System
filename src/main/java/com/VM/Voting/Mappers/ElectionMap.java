package com.VM.Voting.Mappers;

import com.VM.Voting.DTOs.ElectionDto;
import com.VM.Voting.Entities.ElectionTimerEn;

public class ElectionMap {
    public static ElectionDto EntityToDto(ElectionTimerEn electionTimerEn){
        ElectionDto electionDto=new ElectionDto();
        electionDto.setElectionId(electionTimerEn.getId());
        electionDto.setPost(electionTimerEn.getPost().name());
        electionDto.setCourse(electionTimerEn.getCourse().name());
        electionDto.setCreatedBy(electionTimerEn.getCreatedBy().getAdminName());
        electionDto.setSession(electionTimerEn.getSession());
        electionDto.setCreatedAt(electionTimerEn.getCreatedAt());
        electionDto.setLiveStatus(electionTimerEn.isLive());
        return electionDto;
    }
}
