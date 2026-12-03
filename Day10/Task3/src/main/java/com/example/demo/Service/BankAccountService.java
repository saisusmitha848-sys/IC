
package com.example.demo.Service;

import com.example.demo.Entity.BankAccount;
import com.example.demo.Repository.BankAccountRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class BankAccountService {

    private final BankAccountRepository repo;

    public BankAccountService(BankAccountRepository repo) {
        this.repo = repo;
    }

    // Create Account
    public BankAccount create(BankAccount account) {

        if (account.getAccountNumber() == null ||
                account.getAccountNumber().isBlank()) {
            throw new RuntimeException("Account number is required");
        }

        if (account.getAccountHolderName() == null ||
                account.getAccountHolderName().isBlank()) {
            throw new RuntimeException("Account holder name is required");
        }

        if (account.getBalance() == null ||
                account.getBalance().compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("Invalid initial balance");
        }

        if (repo.existsByAccountNumber(account.getAccountNumber())) {
            throw new RuntimeException("Account number already exists");
        }

        return repo.save(account);
    }

    // Get All Accounts
    public List<BankAccount> getAll() {
        return repo.findAll();
    }

    // Get Account By ID
    public BankAccount getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    // Update Account
    public BankAccount update(int id, BankAccount newAccount) {

        BankAccount old = getById(id);

        if (newAccount.getAccountNumber() == null ||
                newAccount.getAccountNumber().isBlank()) {
            throw new RuntimeException("Account number is required");
        }

        if (newAccount.getAccountHolderName() == null ||
                newAccount.getAccountHolderName().isBlank()) {
            throw new RuntimeException("Account holder name is required");
        }

        if (newAccount.getBalance() == null ||
                newAccount.getBalance().compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("Invalid balance");
        }

        if (!old.getAccountNumber().equals(newAccount.getAccountNumber())
                && repo.existsByAccountNumber(newAccount.getAccountNumber())) {
            throw new RuntimeException("Account number already exists");
        }

        old.setAccountHolderName(newAccount.getAccountHolderName());
        old.setAccountNumber(newAccount.getAccountNumber());
        old.setAccountType(newAccount.getAccountType());
        old.setBranchName(newAccount.getBranchName());
        old.setBalance(newAccount.getBalance());
        old.setPhoneNumber(newAccount.getPhoneNumber());
        old.setAccountStatus(newAccount.getAccountStatus());

        return repo.save(old);
    }

    // Delete Account
    public String delete(int id) {
        BankAccount account = getById(id);
        repo.delete(account);
        return "Account deleted successfully";
    }

    // Search By Account Number
    public BankAccount getByAccountNumber(String number) {
        return repo.findByAccountNumber(number)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    // Search By Account Type
    public List<BankAccount> getByType(String type) {
        return repo.findByAccountTypeIgnoreCase(type);
    }

    // Deposit Money
    public BankAccount deposit(int id, BigDecimal amount) {

        BankAccount account = getById(id);

        checkTransaction(account, amount);

        account.setBalance(account.getBalance().add(amount));

        return repo.save(account);
    }

    // Withdraw Money
    public BankAccount withdraw(int id, BigDecimal amount) {

        BankAccount account = getById(id);

        checkTransaction(account, amount);

        if (account.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance().subtract(amount));

        return repo.save(account);
    }

    // Common Transaction Validation
    private void checkTransaction(BankAccount account, BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Amount must be greater than zero");
        }

        if (!"ACTIVE".equalsIgnoreCase(account.getAccountStatus())) {
            throw new RuntimeException("Account is inactive");
        }
    }
}
