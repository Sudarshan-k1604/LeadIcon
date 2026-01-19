package com.leadicon.rule_engine.service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Service;

import com.leadicon.rule_engine.model.Transaction;

@Service
public class RuleEngineService {

    // Thread-safe in-memory storage for rules
    private final List<String> activeRules = new CopyOnWriteArrayList<>();
    private final ExpressionParser parser = new SpelExpressionParser();

    public void saveRules(List<String> rules) {
        activeRules.addAll(rules);
    }

    public List<String> getAllRules() {
        return new ArrayList<>(activeRules);
    }

    public List<Transaction> evaluate(List<Transaction> transactions) {
        return transactions.stream()
                .filter(this::isMatch)
                .toList();
    }

    private boolean isMatch(Transaction transaction) {
        StandardEvaluationContext context = new StandardEvaluationContext(transaction);
        for (String rule : activeRules) {
            try {
                // Evaluates if the transaction fits the rule string
                Boolean result = parser.parseExpression(rule).getValue(context, Boolean.class);
                if (Boolean.TRUE.equals(result)) return true;
            } catch (Exception e) {
                
            }
        }
        return false;
    }
}