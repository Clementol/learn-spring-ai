package com.github.Clementol.learn_spring_ai.service;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AiServiceTests {

    @Autowired
    AiService aiService;
//    public AiServiceTests(AiService aiService) {
//        this.aiService = aiService;
//    }

    @Test
    public void testGetJoke() {
        var joke = aiService.getJoke("programmers");
        System.out.println(joke);
    }
}
