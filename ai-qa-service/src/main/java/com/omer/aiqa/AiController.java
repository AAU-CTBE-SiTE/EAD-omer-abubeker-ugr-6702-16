package com.omer.aiqa;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final OllamaClient ollamaClient;
    private final FactsService factsService;
    private final AnswerService answerService;

    public AiController(OllamaClient ollamaClient, FactsService factsService, AnswerService answerService) {
        this.ollamaClient = ollamaClient;
        this.factsService = factsService;
        this.answerService = answerService;
    }

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request) {
        return new ChatResponse(ollamaClient.generate(request.question()));
    }

    @GetMapping("/customers/{id}/facts")
    public CustomerFacts facts(@PathVariable Long id) {
        return factsService.getFactsForCustomer(id);
    }

    @PostMapping("/ask")
    public AskResponse ask(@RequestBody ChatRequest request) {
        return answerService.ask(request.question());
    }
}