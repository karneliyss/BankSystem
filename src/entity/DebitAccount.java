package entity;

import entity.enumeration.Currency;
import exception.InvalidTransactionException;

import java.math.BigDecimal;

public class DebitAccount extends Account {
    private final BigDecimal interestRate;

    public DebitAccount(Client owner, BigDecimal initialBalance, Currency currency, BigDecimal interestRate) {
        super(owner, initialBalance, currency);
        this.interestRate = interestRate;
    }

    @Override
    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidTransactionException("Amount must be greater than zero");
        }
        balance = balance.add(amount);
    }

    @Override
    public void withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidTransactionException("Amount must be greater than zero");
        }
        balance = balance.subtract(amount);
    }


    @Override
    public void applyInterest() {
        //balance = balance.multiply(interestRate);
    }


}
