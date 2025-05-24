package entity;

import entity.enumeration.Currency;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public abstract class Account {
    protected final UUID id;
    protected BigDecimal balance;
    protected final Currency currency;
    protected final LocalDateTime openingDateTime;
    protected boolean isActive;
    protected final Client owner;

    public Account(Client owner, BigDecimal initialBalance, Currency currency) {
        id = UUID.randomUUID();
        balance = initialBalance;
        this.currency = currency;
        openingDateTime = LocalDateTime.now();
        isActive = true;
        this.owner = owner;
    }

    public UUID getId() {
        return id;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public Currency getCurrency() {
        return currency;
    }

    public LocalDateTime getOpeningDateTime() {
        return openingDateTime;
    }

    public boolean isActive() {
        return isActive;
    }

    public Client getOwner() {
        return owner;
    }

    public abstract void deposit(BigDecimal amount);

    public abstract void withdraw(BigDecimal amount);

    public abstract void applyInterest();
}
