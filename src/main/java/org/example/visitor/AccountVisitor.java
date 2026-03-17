package org.example.visitor;

import org.example.element.CheckingAccount;
import org.example.element.SavingsAccount;

public interface AccountVisitor<R> {
    R visit(SavingsAccount account);
    R visit(CheckingAccount account);
}
