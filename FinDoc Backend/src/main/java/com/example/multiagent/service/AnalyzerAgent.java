package com.example.multiagent.service;

import com.azure.ai.openai.OpenAIClient;
import com.azure.ai.openai.models.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnalyzerAgent {

    @Autowired
    private OpenAIClient client;

    private static final String DEPLOYMENT = "gpt-4o-mini";

    public String analyze(String doc) {

        String prompt = """
                You are a Financial Insights Agent.
                Analyze the document and provide:

                • Key insights  
                • Risks  
                • Opportunities  
                • Business/financial health summary  
                • Trend interpretation  
                • Movement outlook (UP / DOWN / NEUTRAL with reasoning)

                Use ONLY the information in the document.
                Keep the content Structured 
                
                Document:
                """ + doc;

        ChatCompletionsOptions opts = new ChatCompletionsOptions(
                List.of(new ChatRequestUserMessage(prompt)));

        ChatCompletions res =
                client.getChatCompletions(DEPLOYMENT, opts);

        return res.getChoices().get(0).getMessage().getContent();
    }
}
