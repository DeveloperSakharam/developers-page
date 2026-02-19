package com.drools.service;

import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.springframework.stereotype.Service;

import com.drools.model.LoanDecision;
import com.drools.model.LoanRequest;

@Service
public class DroolsRuleService {

    private final KieContainer kieContainer;

    public DroolsRuleService() {
        KieServices ks = KieServices.Factory.get();
        this.kieContainer = ks.getKieClasspathContainer();
    }

    public LoanDecision executeRules(LoanRequest request) {

        KieSession session = kieContainer.newKieSession("loan-session");

        LoanDecision decision = new LoanDecision();
        decision.setApproved(false);

        session.insert(request);
        session.insert(decision);
        session.fireAllRules();
        session.dispose();

        return decision;
    }
}
