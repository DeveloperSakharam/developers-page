package com.drools.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.drools.model.LoanDecision;
import com.drools.model.LoanRequest;
import com.drools.service.LoanDecisionService;

@RestController
@RequestMapping("/api/loan")
public class LoanController {

    private final LoanDecisionService service;

    public LoanController(LoanDecisionService service) {
        this.service = service;
    }

    @PostMapping("/evaluate")
    public LoanDecision evaluate(@RequestBody LoanRequest request) {
        return service.processLoan(request);
    }
}
