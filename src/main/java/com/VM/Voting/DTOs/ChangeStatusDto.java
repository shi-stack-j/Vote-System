package com.VM.Voting.DTOs;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ChangeStatusDto {
    private boolean NewStatus;
    private List<Long> CandidateIds=new ArrayList<>();
}
