package com.VM.Voting.Mappers;

import com.VM.Voting.DTOs.WinnerDto;
import com.VM.Voting.Entities.WinnerEn;

public class WinnerMap {
    public static WinnerDto EntityDto(WinnerEn winnerEn){
        WinnerDto winnerDto=new WinnerDto();
        winnerDto.setPost(winnerEn.getPost().name());
        winnerDto.setSession(winnerEn.getSession());
        winnerDto.setSection(winnerEn.getSection());
        winnerDto.setCourse(winnerEn.getCourse().name());
        winnerDto.setStudentId(winnerEn.getStudent_ID());
        winnerDto.setCreatedAt(winnerEn.getCreatedAt());
        winnerDto.setStudentName(winnerEn.getStudent_Name());
        return winnerDto;
    }
}
