package com.VM.Voting.DTOs;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AdminLogin {
    @NotNull(message ="Admin Name is required")
    private String AdminName;
    @NotNull(message = "Password is required")
    private String password;
}
