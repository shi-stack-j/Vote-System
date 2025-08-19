package com.VM.Voting.Mappers;

import com.VM.Voting.DTOs.CandidateDto;
import com.VM.Voting.Entities.CandidateEn;

public class CandidateMap {
    public static CandidateDto EntityToDto(CandidateEn candidateEn){
        if(candidateEn==null){
            return null;
        }
        CandidateDto candidateDto=new CandidateDto();
        candidateDto.setWinner(candidateEn.isWinner());
        candidateDto.setId(candidateEn.getId());
        candidateDto.setPost(candidateEn.getPostEnum());
        candidateDto.setCandidateId(candidateEn.getStudentId().getStudentID());
        candidateDto.setManifesto(candidateEn.getManifesto());
        candidateDto.setCreatedAt(candidateEn.getCreatedAt());
        candidateDto.setIsApproved(candidateEn.isApproved());
        candidateDto.setCandidateName(candidateEn.getCandidateName());
        candidateDto.setCourse(candidateEn.getStudentId().getCourse().name());
        candidateDto.setSection(candidateEn.getStudentId().getSection());
        candidateDto.setSession(candidateEn.getStudentId().getSession());
        return candidateDto;
    }
}
