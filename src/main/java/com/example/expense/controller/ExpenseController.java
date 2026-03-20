package com.example.expense.controller;

import com.example.expense.entity.Expense;
import com.example.expense.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

        @Autowired
        private ExpenseService expenseService;

        @PostMapping
        public ResponseEntity<Expense> createNewExpence(@RequestBody Expense expense){
                Expense saved =expenseService.saveExpense(expense);
                return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        }

        @GetMapping
        public ResponseEntity<List<Expense>> getAllExpense(){
            List<Expense> expenses =expenseService.getAll();
            return ResponseEntity.ok(expenses);
        }

        @GetMapping("/{myid}")
        public ResponseEntity<Expense> getExpenseById(@PathVariable Long myid){
          Expense expense =expenseService.getExpenseById(myid);
          return ResponseEntity.ok(expense);
        }

        @PutMapping("/{myid}")
        public ResponseEntity<Expense> updateExpense(@PathVariable Long myid,@RequestBody Expense expense){
            Expense newexpense=expenseService.updateExpense(myid,expense);
            return ResponseEntity.ok(newexpense);
        }

        @DeleteMapping("/{myid}")
        public ResponseEntity<String> deleteExpense(@PathVariable Long myid){
            expenseService.deleteExpense(myid);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Deleted");
        }

        @GetMapping("/summary")
        public ResponseEntity<Double> getOverallSummary(){
            return ResponseEntity.ok(expenseService.getSummary());
        }

        @GetMapping("/summary/{month}")
        public ResponseEntity<Double> getMonthlySummary(@PathVariable Integer month){
            return ResponseEntity.ok(expenseService.getMonthlySummary(month));
        }


}
