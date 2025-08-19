package com.VM.Voting.DTOs;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class StudentLogin {
    @NotNull(message = "StudentID is must")
    @Size(min=6,message = "Enter valid id")
    private String studentId;
    @NotNull(message = "password is must")
    private String password;
}
