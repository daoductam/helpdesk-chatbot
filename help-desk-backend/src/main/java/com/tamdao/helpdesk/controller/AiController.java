package com.tamdao.helpdesk.controller;

import com.tamdao.helpdesk.service.AiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/helpdesk")
@RequiredArgsConstructor
public class AiController {

    private final AiService aiService;

    @PostMapping
    public ResponseEntity<String> getAiResponse(@RequestBody String query, @RequestHeader("ConversationId") String conversationId) {
        String response = aiService.getResponseFromAssistant(query, conversationId);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/stream")
    public Flux<String> streamAiResponse(@RequestBody String query, @RequestHeader("ConversationId") String conversationId) {
        return this.aiService.streamResponseFromAssistant(query, conversationId);
    }
}
