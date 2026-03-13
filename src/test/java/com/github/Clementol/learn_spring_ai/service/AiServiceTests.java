package com.github.Clementol.learn_spring_ai.service;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.ai.document.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;


@SpringBootTest
public class AiServiceTests {

    @Autowired
    private AiService aiService;

//    @Test
//    @Disabled
//    public void testStoreData() {
//        aiService.ingestDataToVectorStore();
//    }

//    @Test
//    public void testGetJoke() {
//        var joke = aiService.getJoke("programmers");
//        System.out.println(joke);
//    }

//    @Test
//    public void testEmbedText() {
//        var embed = aiService.getEmbedding("This is not that big");
//        System.out.println(embed.length);
//        for (float e: embed) {
//            System.out.println(e+ " ");
//        }
//    }


    @Test
//    @Disabled
    public void similaritySearch() {
        var res = aiService.similaritySearch("space move");
        for (var doc: res) {
            System.out.println(doc);
        }
    }
}
