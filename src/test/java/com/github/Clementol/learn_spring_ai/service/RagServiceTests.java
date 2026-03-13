package com.github.Clementol.learn_spring_ai.service;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@Slf4j
@SpringBootTest
public class RagServiceTests {

    @Autowired
    private RAGService ragService;

    @Test
    @Disabled
    public void testIngest() {
         ragService.ingestPdfToVectorStore();
        log.info("DONE INGESTING");
    }

    @Test
    @Disabled
    public void testAskAI() {
        var res = ragService.askAI("How to connect to my discord account");

        System.out.println(res);
    }

    @Test
    public void testAskAIWithAdvisors() {
        var res = ragService.askAIWithAdvisors("how should i go about the opt", "ola123");

        System.out.println(res);
    }

}
