package org.example.element;

import lombok.Getter;
import org.example.visitor.AccountVisitor;

/**
 * Concrete class that implements the Account interface and represents a savings account.
 */
@Getter
public class SavingsAccount implements Account {
    private double balance;

    public SavingsAccount(double balance) {
        this.balance = balance;
    }

    @Override
    public <R> R accept(AccountVisitor<R> visitor) {
        return visitor.visit(this);
    }
}
