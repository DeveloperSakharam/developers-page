package com.drools.service;

import org.springframework.stereotype.Service;

import com.drools.model.LoanDecision;
import com.drools.model.LoanRequest;

@Service
public class LoanDecisionService {

    private final DroolsRuleService droolsService;
    private final LlmExplanationService llmService;

    public LoanDecisionService(
        DroolsRuleService droolsService,
        LlmExplanationService llmService
    ) {
        this.droolsService = droolsService;
        this.llmService = llmService;
    }

    public LoanDecision processLoan(LoanRequest request) {

        LoanDecision decision = droolsService.executeRules(request);

        String explanation = llmService.explainDecision(request, decision);
        decision.setDecisionReason(
            decision.getDecisionReason() + " | " + explanation
        );

        return decision;
    }
}
