package com.example.ai.ask_service.Controller;

import com.example.ai.ask_service.DTO.ExtractRequest;
import com.example.ai.ask_service.DTO.PersonDTO;
import com.example.ai.ask_service.DTO.askRequest;
import com.example.ai.ask_service.DTO.askResponse;
import com.example.ai.ask_service.Service.ExtractService;
import com.example.ai.ask_service.Service.askService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MainController {
    private final askService askService;
    private final ExtractService extractService;

    public MainController(askService askService, ExtractService extractService) {
        this.askService = askService;
        this.extractService = extractService;
    }

    @PostMapping("/ask")
    public ResponseEntity<askResponse> ask(@Valid @RequestBody askRequest request){
        String answer= askService.askQuestion(request.getQuestion());
        return ResponseEntity.ok(new askResponse(answer));
    }

    @PostMapping("/extract")
    public ResponseEntity<PersonDTO> ask( @RequestBody ExtractRequest request){
        PersonDTO answer= extractService.extract(request.getText());
        return ResponseEntity.ok(answer);
    }
}
