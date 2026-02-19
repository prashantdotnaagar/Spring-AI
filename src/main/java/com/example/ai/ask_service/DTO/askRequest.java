package com.example.ai.ask_service.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class askRequest {
    @NotBlank(message = "Question cannot be empty")
    private String question;
}
