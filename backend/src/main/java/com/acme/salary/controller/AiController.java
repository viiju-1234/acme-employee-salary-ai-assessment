package com.acme.salary.controller;

import com.acme.salary.ai.RagService;
import com.acme.salary.dto.AskRequest;
import com.acme.salary.dto.AskResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "http://localhost:4200")
public class AiController {
    private final RagService r;

    public AiController(RagService r) {
        this.r = r;
    }

    public record DocumentRequest(String title, String content) {}

    @PostMapping("/documents")
    Map<String, Object> add(@RequestBody DocumentRequest q) {
        if (q.title() == null || q.title().isBlank() || q.content() == null || q.content().isBlank()) {
            throw new IllegalArgumentException("Title and content are required");
        }
        return r.add(q.title(), q.content());
    }

    @PostMapping("/ask")
    AskResponse ask(@Valid @RequestBody AskRequest q) {
        return r.ask(q);
    }
}
