
package com.example.demo.Controller;

import com.example.demo.DAO.AmountRequest;
import com.example.demo.Entity.BankAccount;
import com.example.demo.Service.BankAccountService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin (origins = "*")
@RestController
@RequestMapping("/api/accounts")
public class BankAccountController {

    private final BankAccountService service;

    public BankAccountController(BankAccountService service) {
        this.service = service;
    }

    // Create Account
    @PostMapping
    public BankAccount create(@RequestBody BankAccount account) {
        return service.create(account);
    }

    // Get All Accounts
    @GetMapping
    public List<BankAccount> getAll() {
        return service.getAll();
    }

    // Get Account By ID
    @GetMapping("/{id}")
    public BankAccount getById(@PathVariable int id) {
        return service.getById(id);
    }

    // Update Account
    @PutMapping("/{id}")
    public BankAccount update(@PathVariable int id,
                              @RequestBody BankAccount account) {
        return service.update(id, account);
    }

    // Delete Account
    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        return service.delete(id);
    }

    // Search By Account Number
    @GetMapping("/number/{accountNumber}")
    public BankAccount getByNumber(@PathVariable String accountNumber) {
        return service.getByAccountNumber(accountNumber);
    }

    // Search By Account Type
    @GetMapping("/type/{accountType}")
    public List<BankAccount> getByType(@PathVariable String accountType) {
        return service.getByType(accountType);
    }

    // Deposit Money
    @PutMapping("/{id}/deposit")
    public BankAccount deposit(@PathVariable int id,
                               @RequestBody AmountRequest request) {
        return service.deposit(id, request.getAmount());
    }

    // Withdraw Money
    @PutMapping("/{id}/withdraw")
    public BankAccount withdraw(@PathVariable int id,
                                @RequestBody AmountRequest request) {
        return service.withdraw(id, request.getAmount());
    }
}
