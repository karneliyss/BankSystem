package entity;

import entity.enumeration.Currency;
import exception.InvalidTransactionException;

import java.math.BigDecimal;
import java.math.RoundingMode;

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
        balance = balance.add(amount.setScale(2, RoundingMode.HALF_EVEN));
    }

    @Override
    public void withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidTransactionException("Amount must be greater than zero");
        }
        if (balance.compareTo(amount) < 0) {
            throw new InvalidTransactionException("You can't withdraw negative amount");
        }
        balance = balance.subtract(amount.setScale(2, RoundingMode.HALF_EVEN));
    }


    @Override
    public void applyInterest() {
        BigDecimal rate = balance.multiply(interestRate).divide(BigDecimal.valueOf(36500),
                RoundingMode.HALF_EVEN).setScale(2, RoundingMode.HALF_EVEN);
        balance = balance.add(rate);
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }


}
