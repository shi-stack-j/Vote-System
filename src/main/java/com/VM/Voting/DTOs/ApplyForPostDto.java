package com.VM.Voting.DTOs;

import com.VM.Voting.Entities.PostEnum;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ApplyForPostDto {
    @NotNull
    private PostEnum Post;
    @NotNull
    @Size(min=10, max=200)
    private String Manifesto;
}
