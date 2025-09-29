package com.johnscodinglab.customer;

public record CustomerRegistrationRequest(
        String name,
        String email,
        Integer age
) {
}
