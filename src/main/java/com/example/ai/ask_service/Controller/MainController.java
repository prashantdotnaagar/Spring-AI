package com.example.ai.ask_service.Controller;

import com.example.ai.ask_service.DTO.ExtractRequest;
import com.example.ai.ask_service.DTO.PersonDTO;
import com.example.ai.ask_service.DTO.askRequest;
import com.example.ai.ask_service.DTO.askResponse;
import com.example.ai.ask_service.Service.ExtractService;
import com.example.ai.ask_service.Service.SemanticSearchService;
import com.example.ai.ask_service.Service.askService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class MainController {
    private final askService askService;
    private final ExtractService extractService;
    private final SemanticSearchService semanticSearchService;

    public MainController(askService askService, ExtractService extractService, SemanticSearchService semanticSearchService) {
        this.askService = askService;
        this.extractService = extractService;
        this.semanticSearchService = semanticSearchService;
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

    @GetMapping("/semanticSearch")
    public String search(@RequestParam String query) {
        return semanticSearchService.search(query);
    }
}
