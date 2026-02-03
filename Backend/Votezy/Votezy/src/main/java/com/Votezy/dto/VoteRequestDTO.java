package com.Votezy.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data

public class VoteRequestDTO {

    @NotNull(message = "Voter Id is required")
    private  Long voterId;

    @NotNull(message = "Candidate Id is required")
    private Long candidateId;
}
