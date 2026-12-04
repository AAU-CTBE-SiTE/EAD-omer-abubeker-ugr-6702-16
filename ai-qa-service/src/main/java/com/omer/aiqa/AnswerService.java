package com.omer.aiqa;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.stream.Collectors;

@Service
public class AnswerService {

    private static final Logger log = LoggerFactory.getLogger(AnswerService.class);

    private final QuestionParser parser;
    private final FactsService factsService;
    private final OllamaClient ollamaClient;

    public AnswerService(QuestionParser parser, FactsService factsService, OllamaClient ollamaClient) {
        this.parser = parser;
        this.factsService = factsService;
        this.ollamaClient = ollamaClient;
    }

    public AskResponse ask(String question) {
        if (question == null || question.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Question must not be empty");
        }
        Long customerId = parser.findCustomerId(question);
        if (customerId == null) {
            return new AskResponse("I could not tell which customer you mean. Try: "
                    + "\"How many orders does customer 1 have?\" or mention a customer's name.", null, "none");
        }

        CustomerFacts facts;
        try {
            facts = factsService.getFactsForCustomer(customerId);
        } catch (ResponseStatusException e) {
            if (e.getStatusCode() == HttpStatus.NOT_FOUND) {
                return new AskResponse("There is no customer with id " + customerId + ".", customerId, "none");
            }
            throw e;
        }

        try {
            String answer = ollamaClient.generate(buildPrompt(question, facts));
            if (answer.contains(String.valueOf(facts.orderCount()))) {
                return new AskResponse(answer, customerId, "ollama");
            }
            log.warn("Ollama answer did not contain the real order count; using template");
        } catch (ResponseStatusException e) {
            log.warn("Ollama unavailable, using template answer: {}", e.getReason());
        }
        return new AskResponse(buildTemplateAnswer(facts), customerId, "template");
    }

    private String buildPrompt(String question, CustomerFacts facts) {
        return "You are the assistant of a computer shop. Answer the question using ONLY the facts below. "
                + "Do not invent anything and do not recalculate: use the numbers exactly as given. "
                + "Keep the answer short. Mention each order with its quantity, brand, model and status.\n\n"
                + "FACTS:\n"
                + "Customer: " + facts.customer().name() + " (id " + facts.customer().id() + ")\n"
                + "Number of orders: " + facts.orderCount() + "\n"
                + "Total value of all orders (including cancelled): " + money(facts.totalSpent()) + "\n"
                + "Orders:\n" + orderLines(facts) + "\n\n"
                + "QUESTION: " + question + "\n"
                + "ANSWER:";
    }

    private String buildTemplateAnswer(CustomerFacts facts) {
        String name = facts.customer().name();
        if (facts.orderCount() == 0) {
            return name + " has no orders.";
        }
        String items = facts.orders().stream()
                .map(o -> o.quantity() + " x " + o.brand() + " " + o.model()
                        + " (" + o.status() + ", " + money(o.price()) + " each)")
                .collect(Collectors.joining("; "));
        return name + " has " + facts.orderCount() + (facts.orderCount() == 1 ? " order" : " orders")
                + " with a total value of " + money(facts.totalSpent()) + ". Orders: " + items + ".";
    }

    private String orderLines(CustomerFacts facts) {
        if (facts.orders().isEmpty()) {
            return "(none)";
        }
        return facts.orders().stream()
                .map(o -> "- " + o.quantity() + " x " + o.brand() + " " + o.model()
                        + " [" + o.category() + ", " + o.specs() + "], unit price "
                        + money(o.price()) + ", status " + o.status())
                .collect(Collectors.joining("\n"));
    }

    private String money(BigDecimal value) {
        return value.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }
}