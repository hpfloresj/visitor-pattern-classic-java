package org.example.element;

import lombok.Getter;
import org.example.visitor.AccountVisitor;

/**
 * Concrete class that implements the Account interface and represents a checking account.
 */
@Getter
public class CheckingAccount implements Account {
    private double balance;

    public CheckingAccount(double balance) {
        this.balance = balance;
    }

    @Override
    public <R> R accept(AccountVisitor<R> visitor) {
        return visitor.visit(this);
    }
}
