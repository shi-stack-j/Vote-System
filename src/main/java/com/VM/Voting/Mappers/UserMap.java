package com.VM.Voting.Mappers;

import com.VM.Voting.DTOs.StudentDto;
import com.VM.Voting.Entities.UserEn;

public class UserMap {
    public static StudentDto EntityToDto(UserEn userEn){
            StudentDto studentDto=new StudentDto();
            studentDto.setId(userEn.getId());
            studentDto.setStudentEmail(userEn.getStudentEmail());
            studentDto.setStudentName(userEn.getStudentName());
            studentDto.setStudentCreatedBy(userEn.getCreatedBy().getAdminName());
            studentDto.setStudentCreatedAt(userEn.getCreatedAt());
            studentDto.setAppliedForCandidate(userEn.isAppliedForCandidate());
            studentDto.setStudentId(userEn.getStudentID());
            studentDto.setImageUrl(userEn.getImageUrl());
            studentDto.setSection(userEn.getSection());
            studentDto.setCourse(userEn.getCourse().name());
            studentDto.setSession(userEn.getSession());
            return studentDto;
    }
}
