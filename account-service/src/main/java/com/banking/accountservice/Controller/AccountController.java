package com.banking.accountservice.Controller;

import com.banking.accountservice.Service.AccountService;
import com.banking.accountservice.dto.AccountResponse;
import com.banking.accountservice.dto.CreateAccountRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/v1/accounts")
@Slf4j
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;
    @PostMapping
public ResponseEntity<AccountResponse> createAccount(
        @Valid @RequestBody CreateAccountRequest request
        ){
    return ResponseEntity.status(HttpStatus.CREATED).body(accountService.createAccount(request));
}
@GetMapping("/{accountNumber}")
public ResponseEntity<AccountResponse>
    getAccount(
            @PathVariable String accountNumber
){
        return ResponseEntity.ok(accountService.getAccount(accountNumber));
}

    @GetMapping("/{accountNumber}/balance")
    public ResponseEntity<BigDecimal>
    getBalance(
            @PathVariable String accountNumber
    ){
        return ResponseEntity.ok(accountService.getBalance(accountNumber));
    }
@PutMapping ("/{accountNumber}/block")
    public ResponseEntity<String> blockAccount(
            @PathVariable String accountNumber
    ){
      accountService.blockAccount(accountNumber);
      return ResponseEntity.ok().body("Account Blocked Successfully");
    }


//     saga step 1
//    also called by transaction service when transfer is initiated

    public RequestEntity<String> deductBalance(
            @PathVariable String accountNumber,
            @RequestParam BigDecimal amount){
        accountService.deductBalance(accountNumber,amount);
        return RequestEntity.ok(body "Balance Deducted Successfully");
    }
     //SAGA step 4
//compensating and transaction endpoint
    //Called by transaction Service in 2 Scenarios
    // 1- fraud detector(Refund Sender)-- undo step 1
    // 2- Transaction Completed -> Credit receiver
@PutMapping(
        "/{accountNumber}/credit"
)
    public RequestEntity<String> creditBalance(
       @PathVariable String accountNumber,
       @RequestParam BigDecimal account
    ){
        accountService.creditBalance(accountNumber,amount);
        return RequestEntity.ok(body "Balance credited successfully");
    }
}

