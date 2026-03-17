package org.example;

import org.example.element.Account;
import org.example.element.CheckingAccount;
import org.example.element.SavingsAccount;
import org.example.visitor.AccountVisitor;
import org.example.visitor.FeeCalculatorVisitor;
import org.example.visitor.InterestVisitor;

import java.util.List;

/**
 * Ventajas:
 * - Permite agregar nuevas operaciones sin modificar las clases
 * - Mantiene Single Responsibility
 * - Evita clases con demasiados métodos
 * Desventajas:
 * - Si agregas un nuevo tipo de elemento, debes modificar todos los visitors.
 * Cuando usar:
 * 	- Una estructura estable de objetos
 * 	- Muchas operaciones diferentes
 * 	- Quieres evitar modificar las clases base constantemente
 */
public class Main {

    public static void main(String[] args) {
        List<Account> accounts = List.of(
                new SavingsAccount(1000),
                new CheckingAccount(2000)
        );

        AccountVisitor<Double> feeVisitor = new FeeCalculatorVisitor();
        AccountVisitor<Double> interestVisitor = new InterestVisitor();

        for (Account account : accounts) {
            double fee = account.accept(feeVisitor);
            double interest = account.accept(interestVisitor);
            System.out.println("Interest: " + interest);
            System.out.println("Fee: " + fee);
            System.out.println("-----------------------------");
        }
    }
}