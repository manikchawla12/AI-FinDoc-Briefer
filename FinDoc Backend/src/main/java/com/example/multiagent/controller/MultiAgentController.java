package com.example.multiagent.controller;

import com.example.multiagent.service.OrchestratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/agents")
public class MultiAgentController {

    @Autowired
    private OrchestratorService orchestrator;

    @PostMapping("/process")
    public ResponseEntity<Map<String, String>> processDoc(
            @RequestBody Map<String, String> req) {

        String document = req.get("document");

        Map<String, String> result = orchestrator.processDocument(document);

        return ResponseEntity.ok(result);
    }
}
