package service;

import entity.Account;
import entity.Client;
import entity.Transaction;
import entity.enumeration.Currency;

import java.math.BigDecimal;

import java.util.*;

public class BankSystem {
    private final List<Account> accounts;
    private final List<Client> clients;
    private final List<Transaction> transactions;
    private final Map<Currency, BigDecimal> exchangeRates;


    public BankSystem() {
        this.accounts = new ArrayList<>();
        this.clients = new ArrayList<>();
        this.transactions = new ArrayList<>();
        this.exchangeRates = new HashMap<>();
        exchangeRates.put(Currency.RUB, BigDecimal.ONE);
        exchangeRates.put(Currency.USD, BigDecimal.valueOf(77));
        exchangeRates.put(Currency.EUR, BigDecimal.valueOf(87));
    }

    public void addAccount(Account account) {
        accounts.add(account);
        account.getOwner().addAccount(account);
    }

    public void addClient(Client client) {
        clients.add(client);
    }

    public Optional<Client> findClientById(UUID id) {
        return clients.stream()
                .filter(client -> client.getId().equals(id))
                .findFirst();
    }

    public Optional<Account> findAccountById(UUID id) {
        return accounts.stream()
                .filter(account -> account.getId().equals(id))
                .findFirst();
    }
}
