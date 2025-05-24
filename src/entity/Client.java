package entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public abstract class Client {
    protected final UUID id;
    protected final LocalDate registrationDate;
    protected final List<Account> accounts;

    public Client() {
        id = UUID.randomUUID();
        registrationDate = LocalDate.now();
        accounts = new ArrayList<>();
    }

    public UUID getId() {
        return id;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public abstract String getInfo();

    public List<Account> addAccount(Account account) {
        accounts.add(account);
    }

    public List<Account> deleteAccount(Account account) {
        accounts.remove(account);
    }
}
