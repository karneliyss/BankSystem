package entity;

import entity.enumeration.OperationType;
import entity.enumeration.Status;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Transaction {

    private final UUID id;
    private final LocalDateTime dateTime;
    private final Account senderAccount;
    private final Account receiverAccount;
    private final BigDecimal amount;
    private final Status status;
    private final String comment;
    private final OperationType operationType;


    public Transaction(Account senderAccount, Account receiverAccount, BigDecimal amount, Status status,
                       String comment, OperationType operationType) {
        this.senderAccount = senderAccount;
        this.receiverAccount = receiverAccount;
        this.amount = amount;
        this.status = status;
        this.comment = comment;
        this.operationType = operationType;
        this.id = UUID.randomUUID();
        this.dateTime = LocalDateTime.now();
    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public Account getSenderAccount() {
        return senderAccount;
    }

    public Account getReceiverAccount() {
        return receiverAccount;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Status getStatus() {
        return status;
    }

    public String getComment() {
        return comment;
    }

    public OperationType getOperationType() {
        return operationType;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", dateTime=" + dateTime +
                ", senderAccount=" + senderAccount +
                ", receiverAccount=" + receiverAccount +
                ", amount=" + amount +
                ", status=" + status +
                ", comment='" + comment + '\'' +
                ", operationType=" + operationType +
                '}';
    }






}
