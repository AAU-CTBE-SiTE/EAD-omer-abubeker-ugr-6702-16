package com.omer.aiqa;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CustomerDto(Long id, String name, String email, String phone, String address) {
}
