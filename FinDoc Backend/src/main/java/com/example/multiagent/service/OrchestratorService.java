package com.example.multiagent.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class OrchestratorService {

    @Autowired
    private BrieferAgent briefer;

    @Autowired
    private AnalyzerAgent analyzer;

    public Map<String, String> processDocument(String doc) {

        String summary = briefer.brief(doc);
        String analysis = analyzer.analyze(doc);

        Map<String, String> result = new HashMap<>();
        result.put("summary", summary);
        result.put("analysis", analysis);

        return result;
    }
}
