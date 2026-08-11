package com.acme.salary.dto; 
import jakarta.validation.constraints.*; 
public record AskRequest(
    @NotBlank String question,
    @Min(1) @Max(10) Integer topK)
    {

    }
