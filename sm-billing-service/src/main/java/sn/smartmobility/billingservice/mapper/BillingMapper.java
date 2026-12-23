package sn.smartmobility.billingservice.mapper;

import org.springframework.stereotype.Component;
import sn.smartmobility.billingservice.dto.AccountRequest;
import sn.smartmobility.billingservice.dto.AccountResponse;
import sn.smartmobility.billingservice.dto.TransactionResponse;
import sn.smartmobility.billingservice.entity.Account;
import sn.smartmobility.billingservice.entity.Transaction;

@Component
public class BillingMapper {

    public Account toEntity(AccountRequest request) {
        return new Account(request.userId(), request.balance(), request.status());
    }

    public AccountResponse toResponse(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getUserId(),
                account.getBalance(),
                account.getStatus());
    }

    public TransactionResponse toResponse(Transaction transaction) {
        return new TransactionResponse(
                transaction.getId(),
                transaction.getAmount(),
                transaction.getType(),
                transaction.getStatut(),
                transaction.getDate(),
                toResponse(transaction.getAccount()));
    }
}
