package com.releaseguard.config;

import com.releaseguard.review.agent.ChangeSummarizer;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.googleai.GoogleAiGeminiChatModel;
import dev.langchain4j.service.AiServices;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.time.Duration;

@Configuration
@Profile("gemini")
public class GeminiConfig {

    @Bean
    public ChatModel geminiChatModel(
            @Value("${GEMINI_API_KEY}") String apiKey,
            @Value("${releaseguard.ai.gemini.model-name}") String modelName
    )
    {

        ChatModel model = GoogleAiGeminiChatModel.builder()
                .apiKey(apiKey)
                .modelName(modelName)
                .timeout(Duration.ofSeconds(45))
                .maxRetries(0)
                .build();

        return model;
    }

    @Bean
    public ChangeSummarizer changeSummarizer(ChatModel chatModel) {
        ChangeSummarizer summarizer = AiServices.create(ChangeSummarizer.class, chatModel);
        return summarizer;
    }
}
