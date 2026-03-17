package org.example.visitor;

import org.example.element.CheckingAccount;
import org.example.element.SavingsAccount;

/**
 * Class that implements the Visitor pattern to calculate fees for different types of accounts.
 */
public class FeeCalculatorVisitor implements AccountVisitor<Double> {
    @Override
    public Double visit(SavingsAccount account) {
        double fee = account.getBalance() * 0.003;
        System.out.println("Savings account[" + account.getBalance() + "]");
        return fee;
    }

    @Override
    public Double visit(CheckingAccount account) {
        double fee = account.getBalance() * 0.001;
        System.out.println("Checking account[" + account.getBalance() + "]");
        return fee;
    }
}
