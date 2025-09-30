package com.travel_ai.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.ollama.api.OllamaApi;
import org.springframework.ai.ollama.api.OllamaOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestClientCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;

@Configuration
public class OllamaConfig {

    @Value("${spring.ai.ollama.base-url}")
    private String baseUrl;

    @Value("${spring.ai.ollama.chat.options.model}")
    private String model;

    @Bean
    public RestClientCustomizer restClientCustomizer() {
        return restClientBuilder -> {
            HttpComponentsClientHttpRequestFactory factory = new HttpComponentsClientHttpRequestFactory();
            factory.setConnectTimeout(10_000);   // 10s connect timeout
            factory.setReadTimeout(300_000);     // 5min read timeout

            restClientBuilder.requestFactory(factory);
        };
    }

    @Bean
    public ChatClient chatClient() {
        OllamaApi ollamaApi = new OllamaApi(baseUrl);

        OllamaOptions options = OllamaOptions.create()
                .withModel(model);

        OllamaChatModel ollamaChatModel = new OllamaChatModel(ollamaApi, options);

        return ChatClient.builder(ollamaChatModel).build();
    }

}
