package com.github.Clementol.learn_spring_ai.dto;

public record Joke(
    String text,
    String category,
    Double laughScore,
    Boolean isNSFW
) {}
