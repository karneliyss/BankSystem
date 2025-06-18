import entity.*;
import entity.enumeration.Currency;
import service.BankSystem;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        BankSystem bankSystem = new BankSystem();

        Client newIndividualClient = new IndividualClient("Вася", "Петров",
                "321323", LocalDate.now());


        Client newCorporateClient = new CorporateClient("Яндекс", "645664564", "ул. Яблочкова");

        bankSystem.addClient(newCorporateClient);
        bankSystem.addClient(newIndividualClient);

        Account debitAccount = new DebitAccount(newIndividualClient, BigDecimal.valueOf(2000), Currency.RUB, BigDecimal.TEN);
        Account creditAccount = new CreditAccount(newCorporateClient, BigDecimal.valueOf(3000),
                Currency.USD, BigDecimal.valueOf(4000.00), BigDecimal.TEN);



        bankSystem.addAccount(debitAccount);
        bankSystem.addAccount(creditAccount);

        bankSystem.transfer(debitAccount.getId(), creditAccount.getId(), BigDecimal.valueOf(100.00), "Оплата подписки");


        System.out.println(bankSystem.getTransactions());
        System.out.println(bankSystem.findAccountById(creditAccount.getId()));
        System.out.println(debitAccount.getBalance());
        System.out.println(creditAccount.getBalance());







    }
}