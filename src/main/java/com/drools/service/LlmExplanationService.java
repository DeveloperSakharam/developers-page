package com.drools.service;

import org.springframework.stereotype.Service;

import com.drools.model.LoanDecision;
import com.drools.model.LoanRequest;

@Service
public class LlmExplanationService {

    public String explainDecision(LoanRequest req, LoanDecision decision) {

        // POC – normally call OpenAI / Azure / Bedrock
        return """
        Loan Decision Explanation:
        Customer credit score is %d.
        Risk category identified as %s.
        Decision made based on banking eligibility rules.
        """.formatted(
                req.getCreditScore(),
                decision.getRiskCategory()
        );
    }
}

