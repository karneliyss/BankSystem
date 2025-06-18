package entity;

import entity.enumeration.Currency;
import exception.InvalidTransactionException;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CreditAccount extends Account {

    protected final BigDecimal creditLimit; //лимит кредита
    protected final BigDecimal commissionRate; //комиссия за исп. кредитных средств

    public BigDecimal getCommissionRate() {
        return commissionRate;
    }

    public BigDecimal getCreditLimit() {
        return creditLimit;
    }

    public CreditAccount(Client owner, BigDecimal initinalBalance, Currency currency,
                         BigDecimal creditLimit, BigDecimal commissionRate) {
        super(owner, initinalBalance, currency);
        this.creditLimit = creditLimit;
        this.commissionRate = commissionRate;
    }


    @Override
    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidTransactionException("Amount must be greater than zero");
        }
        balance = balance.add(amount.setScale(2, RoundingMode.HALF_UP));
    }

    @Override
    public void withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidTransactionException("Amount must be greater than zero");
        }
        if (balance.subtract(amount).compareTo(creditLimit.negate()) < 0) {
            throw new InvalidTransactionException("Cannot withdraw negative amount");
        }
        balance = balance.subtract(amount.setScale(2, RoundingMode.HALF_EVEN));
    }

    @Override
    public void applyInterest() {
        if (balance.compareTo(BigDecimal.ZERO) < 0) {
            BigDecimal rate = balance.abs().multiply(commissionRate).divide(BigDecimal.valueOf(100),
                    RoundingMode.HALF_EVEN);
            balance = balance.subtract(rate);
        }

    }
}
