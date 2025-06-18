package service;

import entity.Account;
import entity.Client;
import entity.CreditAccount;
import entity.Transaction;
import entity.enumeration.Currency;
import entity.enumeration.OperationType;
import entity.enumeration.Status;
import exception.CurrencyMismatchException;
import exception.InvalidTransactionException;

import java.math.BigDecimal;

import java.math.RoundingMode;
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
        exchangeRates.put(Currency.USD, BigDecimal.valueOf(80.00));
        exchangeRates.put(Currency.EUR, BigDecimal.valueOf(100.00));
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

    public Transaction transfer(UUID fromId, UUID toId, BigDecimal amount, String comment) {
        if (fromId.equals(toId)) {
            return recordFailTransaction(null, null, amount,
                    "Нельзя переводить деньги на тот же счет", OperationType.TRANSFER);
        }
        Optional<Account> accountFromOptional = findAccountById(fromId);
        Optional<Account> accountToOptional = findAccountById(toId);
        if (accountFromOptional.isEmpty() || accountToOptional.isEmpty()) {
            return recordFailTransaction(accountFromOptional.orElse(null), accountToOptional.orElse(null),
                    amount, "Некорректный номер счета", OperationType.TRANSFER);
        }
        Account accountFrom = accountFromOptional.get();
        Account accountTo = accountToOptional.get();

        BigDecimal amountTo = amount;


        if (!accountFrom.getCurrency().equals(accountTo.getCurrency())) {
            if (!exchangeRates.containsKey(accountFrom.getCurrency()) ||
                    !exchangeRates.containsKey(accountTo.getCurrency())) {
                throw new CurrencyMismatchException("Неподдерживаемая конвертация валют");
            }
            BigDecimal exchangeRateFrom = exchangeRates.get(accountFrom.getCurrency());
            BigDecimal exchangeRateTo = exchangeRates.get(accountTo.getCurrency());
            amountTo = amount.multiply(exchangeRateFrom).divide(exchangeRateTo, RoundingMode.HALF_EVEN);
        }
        try {
            accountFrom.withdraw(amount);
            accountTo.deposit(amountTo);
            return recordSuccessTransation(accountFrom, accountTo, amount, comment, OperationType.TRANSFER);
        } catch (InvalidTransactionException e) {
            return recordFailTransaction(accountFrom, accountTo, amount, e.getMessage(), OperationType.TRANSFER);
        }
    }

    public Transaction recordFailTransaction(Account fromAccount, Account toAccount, BigDecimal amount,
                                             String comment, OperationType operationType) {
        Transaction failedTransaction = new Transaction(fromAccount, toAccount, amount, Status.FAILED,
                comment, operationType);

        transactions.add(failedTransaction);
        return failedTransaction;
    }

    public Transaction recordSuccessTransation(Account fromAccount, Account toAccount, BigDecimal amount,
                                               String comment, OperationType operationType) {
        Transaction successTransaction = new Transaction(fromAccount, toAccount, amount, Status.SUCCESSFUL,
                comment, operationType);

        transactions.add(successTransaction);
        return successTransaction;
    }

    public void applyDailyInterestCommission() {
        accounts.forEach(account -> {
            account.applyInterest();
        recordSuccessTransation(null, account, BigDecimal.ZERO,
                "Дневное начисление процентов/Снятие комиссии",
                account instanceof CreditAccount ? OperationType.COMMISSION : OperationType.INTEREST);});
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }
}
