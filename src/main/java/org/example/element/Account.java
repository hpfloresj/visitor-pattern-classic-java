package org.example.element;

import org.example.visitor.AccountVisitor;

/**
 * Element that accept visitors.
 */
public interface Account {
    <R> R accept(AccountVisitor<R> visitor);
}
