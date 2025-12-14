package com.example.multiagent.service;

import com.azure.ai.openai.OpenAIClient;
import com.azure.ai.openai.models.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BrieferAgent {

    @Autowired
    private OpenAIClient client;

    private static final String DEPLOYMENT = "gpt-4o-mini";

    public String brief(String doc) {

        String prompt = """
                You are a Document Briefer Agent.
                Summarize the following document in 4–8 clear bullet points.
                Keep it factual, crisp, and professional.

                Document:
                """ + doc;

        ChatCompletionsOptions opts = new ChatCompletionsOptions(
                List.of(new ChatRequestUserMessage(prompt)));


        ChatCompletions res =
                client.getChatCompletions(DEPLOYMENT, opts);

        return res.getChoices().get(0).getMessage().getContent();
    }
}
