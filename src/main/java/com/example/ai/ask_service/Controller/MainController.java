package com.example.ai.ask_service.Controller;

import com.example.ai.ask_service.DTO.ExtractRequest;
import com.example.ai.ask_service.DTO.PersonDTO;
import com.example.ai.ask_service.DTO.askRequest;
import com.example.ai.ask_service.DTO.askResponse;
import com.example.ai.ask_service.Service.DocumentService;
import com.example.ai.ask_service.Service.ExtractService;
import com.example.ai.ask_service.Service.SemanticSearchService;
import com.example.ai.ask_service.Service.askService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api")
public class MainController {
    private final askService askService;
    private final ExtractService extractService;
    private final SemanticSearchService semanticSearchService;
    private final DocumentService documentService;

    public MainController(askService askService, ExtractService extractService, SemanticSearchService semanticSearchService, DocumentService documentService) {
        this.askService = askService;
        this.extractService = extractService;
        this.semanticSearchService = semanticSearchService;
        this.documentService = documentService;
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

    @PostMapping("/document-upload")
    public String upload(@RequestParam MultipartFile file) throws IOException {

        String content = new String(file.getBytes());
        documentService.processDocument(content, file.getOriginalFilename());
        return "Document processed successfully";
    }

    @GetMapping("/document-search")
    public String searchDocument(@RequestParam String query) {
        return semanticSearchService.searchDocument(query);
    }
}
