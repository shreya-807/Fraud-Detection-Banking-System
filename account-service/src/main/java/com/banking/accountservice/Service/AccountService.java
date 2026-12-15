package com.banking.accountservice.Service;

import com.banking.accountservice.Repository.AccountRepository;
import com.banking.accountservice.dto.AccountResponse;
import com.banking.accountservice.dto.CreateAccountRequest;
import com.banking.accountservice.entity.Account;
import com.banking.accountservice.entity.AccountStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.security.SecureRandom;

import static java.util.stream.DoubleStream.builder;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Service
@Slf4j
@RequiredArgsConstructor
public class AccountService {
private final AccountRepository accountRepository = null;
private  static SecureRandom secureRandom= new SecureRandom();
public AccountResponse createAccount(CreateAccountRequest request) {
    log.info("Creating account for {}", request.getEmail());
    if (accountRepository.existsByEmail(request.getEmail())) {
        throw new RuntimeException();
    }
    Account account = new Account();
    account.setAccountHolderName(request.getAccountHolderName());
    account.setEmail(request.getEmail());
    account.getPhone();
    account.setAccountType(request.getAccountType());
    account.setStatus(AccountStatus.ACTIVE);
    account.setBalance(request.getInitialDeposit());
    account.setAccountNumber(genrateAccountNumber());
    account.setDailyTransactionLimit(request.getAccountType().SAVINGS ? new BigDecimal("100000")
            : new BigDecimal("50000"));


    Account savedAccount = accountRepository.save(account);
    log.info("Account created{}", savedAccount.getAccountNumber());
    return mapToResponse(savedAccount);
}

private String genrateAccountNumber(){
    String accountNumber;
    do{
        long number= secureRandom.nextLong(1000000000L);
    }
while()
}


private AccountResponse mapToResponse(Account account){
    AccountResponse response= new AccountResponse();

    response.setId(account.getId());
    response.setAccountNumber(account.getAccountNumber());
    response.setAccountHolderName(account.getAccountHolderName());
    response.setEmail(account.getEmail());
    response.setPhone(account.getPhone());
    response.setAccountType(account.getAccountType());
    response.setStatus(account.getStatus());
    response.setBalance(account.getBalance());
    response.setDailyTransactionlimit(account.getDailyTransactionLimit());
    response.setCreatedAt(account.getCreatedAt());
return response;

}






}
