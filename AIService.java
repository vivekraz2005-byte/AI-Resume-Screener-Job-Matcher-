public class AIService {
    package com.ai.resume;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class AIService {

    private final String API_KEY = "YOUR_OPENAI_API_KEY";

    public String analyze(String resume, String job) {

        String prompt = "Compare resume and job description.\n" +
                "Return:\n1. Match score out of 100\n2. Missing skills\n3. Improvements\n\n" +
                "Resume: " + resume + "\nJob: " + job;

        RestTemplate restTemplate = new RestTemplate();

        Map<String, Object> body = new HashMap<>();
        body.put("model", "gpt-4o-mini");
        body.put("messages", new Object[]{
                Map.of("role", "user", "content", prompt)
        });

        Map response = restTemplate.postForObject(
                "https://api.openai.com/v1/chat/completions",
                body,
                Map.class
        );

        return response.toString();
    }
}
}
