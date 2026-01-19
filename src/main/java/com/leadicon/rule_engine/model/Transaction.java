package com.leadicon.rule_engine.model;

public record Transaction(
    int id, 
    double amount, 
    String type, 
    String category
) {}