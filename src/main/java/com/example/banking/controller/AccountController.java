package com.example.banking.controller;

import com.example.banking.model.Account;
import com.example.banking.model.SavingsAccount;
import com.example.banking.model.CurrentAccount;
import com.example.banking.repository.AccountRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountRepository accountRepo;

    public AccountController(AccountRepository accountRepo) {
        this.accountRepo = accountRepo;
    }

    // Get all accounts
    @GetMapping
    public List<Account> getAllAccounts() {
        return accountRepo.findAll();
    }

    // Create Savings Account
    @PostMapping("/savings")
    public SavingsAccount createSavings(@RequestBody SavingsAccount account) {
        return accountRepo.save(account);
    }

    // Create Current Account
    @PostMapping("/current")
    public CurrentAccount createCurrent(@RequestBody CurrentAccount account) {
        return accountRepo.save(account);
    }

    // Deposit
    @PostMapping("/{id}/deposit")
    public Account deposit(@PathVariable Long id, @RequestParam double amount) {
        Account acc = accountRepo.findById(id).orElseThrow(() -> new RuntimeException("Account not found"));
        acc.deposit(amount);
        return accountRepo.save(acc);
    }

    // Withdraw
    @PostMapping("/{id}/withdraw")
    public Account withdraw(@PathVariable Long id, @RequestParam double amount) {
        Account acc = accountRepo.findById(id).orElseThrow(() -> new RuntimeException("Account not found"));
        acc.withdraw(amount);
        return accountRepo.save(acc);
    }

    // Transfer
    @PostMapping("/transfer")
    public String transfer(@RequestParam Long fromId, @RequestParam Long toId, @RequestParam double amount) {
        Account sender = accountRepo.findById(fromId).orElseThrow(() -> new RuntimeException("Sender not found"));
        Account receiver = accountRepo.findById(toId).orElseThrow(() -> new RuntimeException("Receiver not found"));
        sender.withdraw(amount);
        receiver.deposit(amount);
        accountRepo.save(sender);
        accountRepo.save(receiver);
        return "Transferred $" + amount + " from account " + fromId + " to " + toId;
    }

    // Add interest for savings account
    @PostMapping("/{id}/interest")
    public Account addInterest(@PathVariable Long id) {
        Account acc = accountRepo.findById(id).orElseThrow(() -> new RuntimeException("Account not found"));
        if(acc instanceof SavingsAccount) {
            ((SavingsAccount) acc).addInterest();
            return accountRepo.save(acc);
        }
        throw new RuntimeException("Not a savings account");
    }

    // Delete account
    @DeleteMapping("/{id}")
    public String deleteAccount(@PathVariable Long id) {
        accountRepo.deleteById(id);
        return "Account deleted";
    }
}
