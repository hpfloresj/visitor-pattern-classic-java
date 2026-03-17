package org.example.visitor;

import org.example.element.CheckingAccount;
import org.example.element.SavingsAccount;

public class InterestVisitor implements AccountVisitor<Double> {

    @Override
    public Double visit(SavingsAccount account) {
        return account.getBalance() * 0.05; // 5%
    }

    @Override
    public Double visit(CheckingAccount account) {
        return account.getBalance() * 0.01; // 1%
    }
}
