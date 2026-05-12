
package com.aihiringplatform.ai.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class WeaviateConfig {

    @Value("${weaviate.base-url:http://localhost:8080}")
    private String weaviateBaseUrl;

    @Value("${weaviate.api-key:dummy-api-key}")
    private String weaviateApiKey;

    @Bean
    public RestTemplate weaviateRestTemplate() {
        return new RestTemplate();
    }

    public String getWeaviateBaseUrl() {
        return weaviateBaseUrl;
    }

    public String getWeaviateApiKey() {
        return weaviateApiKey;
    }
}
