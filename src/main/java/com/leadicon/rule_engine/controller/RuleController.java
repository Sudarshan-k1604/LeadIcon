package com.leadicon.rule_engine.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.leadicon.rule_engine.model.Transaction;
import com.leadicon.rule_engine.service.RuleEngineService;

@RestController
@RequestMapping("/api")
public class RuleController {

    private final RuleEngineService service;

    public RuleController(RuleEngineService service) {
        this.service = service;
    }

    @PostMapping("/rules")
    public String addRules(@RequestBody List<String> rules) {
        service.saveRules(rules);
        return "Rules added successfully.";
    }

    @GetMapping("/rules")
    public List<String> getRules() {
        return service.getAllRules();
    }

    @PostMapping("/evaluate")
    public List<Transaction> evaluate(@RequestBody List<Transaction> transactions) {
        return service.evaluate(transactions);
    }
}