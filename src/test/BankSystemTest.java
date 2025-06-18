package test;

import entity.*;
import entity.enumeration.Currency;
import entity.enumeration.OperationType;
import entity.enumeration.Status;
import exception.CurrencyMismatchException;
import org.junit.jupiter.api.*;
import service.BankSystem;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;


public class BankSystemTest {
    private BankSystem bankSystem;
    private Account debitAccount;
    private Account anotherDebitAccount;
    private Account creditAccount;
    private Account anotherCreditAccount;
    private Client individualClient;
    private Client anotherIndividualClient;
    private Client corporateClient;



    @BeforeEach
    public void setUp() {
        bankSystem = new BankSystem();

        individualClient = new IndividualClient("Вася", "Петров", "653456", LocalDate.now());
        anotherIndividualClient = new IndividualClient("Петр", "Васин", "232323", LocalDate.now());
        corporateClient = new CorporateClient("Яндекс", "23232154", "ул. Ленина 53");

        debitAccount = new DebitAccount(individualClient, BigDecimal.valueOf(2000), Currency.RUB,
                BigDecimal.TEN);
        anotherDebitAccount = new DebitAccount(anotherIndividualClient, BigDecimal.valueOf(3000),
                Currency.RUB, BigDecimal.TEN);
        creditAccount = new CreditAccount(corporateClient, BigDecimal.valueOf(3000), Currency.USD, BigDecimal.valueOf(4000),
                BigDecimal.TEN);
        anotherCreditAccount = new CreditAccount(anotherIndividualClient, BigDecimal.valueOf(-1000), Currency.RUB,
                BigDecimal.valueOf(5000), BigDecimal.TEN);


        bankSystem.addClient(individualClient);
        bankSystem.addClient(corporateClient);
        bankSystem.addClient(anotherIndividualClient);
        bankSystem.addAccount(debitAccount);
        bankSystem.addAccount(creditAccount);
        bankSystem.addAccount(anotherDebitAccount);
        bankSystem.addAccount(anotherCreditAccount);
    }

    @Test
    public void testAddAccount() {
        Optional<Account> foundDebitAccount = bankSystem.findAccountById(debitAccount.getId());
        assertTrue(foundDebitAccount.isPresent(), "Дебетовый счет должен быть в системе");
        assertEquals(debitAccount, foundDebitAccount.get(), "Аккаунт должен совпадат с добавленным");

        Optional<Account> foundCreditAccount = bankSystem.findAccountById(creditAccount.getId());
        assertTrue(foundCreditAccount.isPresent(), "Кредитный счет должен быть в системе");
        assertEquals(creditAccount, foundCreditAccount.get(), "Аккаунт должен совпадат с добавленным");
    }

    @Test
    public void testAddClient() {
        Optional<Client> foundIndividualClient = bankSystem.findClientById(individualClient.getId());
        assertTrue(foundIndividualClient.isPresent());
        assertEquals(individualClient, foundIndividualClient.get(), "Клиент должен совпадать с добавленным");

        Optional<Client> foundCorporateClient = bankSystem.findClientById(corporateClient.getId());
        assertTrue(foundCorporateClient.isPresent());
        assertEquals(corporateClient, foundCorporateClient.get());
    }

    @Test
    public void testFindAccountById() {
        Optional<Account> foundDebitAccount = bankSystem.findAccountById(debitAccount.getId());
        assertEquals(debitAccount.getId(), foundDebitAccount.get().getId(), "Id аккаунтов должны совпадать");
    }

    @Test
    public void findClientById() {
        Optional<Client> foundClient = bankSystem.findClientById(corporateClient.getId());
        assertEquals(corporateClient.getId(), foundClient.get().getId(), "Id клиентов должны совпадать");
    }

    @Test
    public void transferDifferentCurrency() {
        Transaction transfer = bankSystem.transfer(debitAccount.getId(), creditAccount.getId(), BigDecimal.valueOf(800),
                "Оплата подписки");
        assertEquals(OperationType.TRANSFER, transfer.getOperationType());
        assertEquals(0, BigDecimal.valueOf(3010.00).compareTo(creditAccount.getBalance()));
        assertEquals(0, BigDecimal.valueOf(1200.00).compareTo(debitAccount.getBalance()));
    }

    @Test
    public void transferSameCurrency() {
        Transaction transfer = bankSystem.transfer(debitAccount.getId(), anotherDebitAccount.getId(), BigDecimal.valueOf(500),
                "За пирожки");
        assertEquals(OperationType.TRANSFER, transfer.getOperationType());
        assertEquals(0, BigDecimal.valueOf(1500).compareTo(debitAccount.getBalance()));
        assertEquals(0, BigDecimal.valueOf(3500).compareTo(anotherDebitAccount.getBalance()));
    }

    @Test
    public void dailyInterestCommission() {
        bankSystem.applyDailyInterestCommission();
        BigDecimal debitBalance = debitAccount.getBalance();
        BigDecimal creditBalance = creditAccount.getBalance();
        BigDecimal anotherCreditBalance = anotherCreditAccount.getBalance();
        assertEquals(0, BigDecimal.valueOf(2001).compareTo(debitBalance));
        assertEquals(0, BigDecimal.valueOf(3000).compareTo(creditBalance));
        assertEquals(0, BigDecimal.valueOf(-1100).compareTo(anotherCreditBalance));
    }
}