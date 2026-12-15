package com.banking.accountservice.Repository;
import com.banking.accountservice.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account,String>{
    boolean existsByEmail(String Email);
}
