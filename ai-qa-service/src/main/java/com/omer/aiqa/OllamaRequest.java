package com.omer.aiqa;

public record OllamaRequest(String model, String prompt, boolean stream) {
}
