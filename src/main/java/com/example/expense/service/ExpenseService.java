package com.example.expense.service;

import com.example.expense.entity.Expense;
import com.example.expense.exception.ResourceNotFoundException;
import com.example.expense.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    public Expense saveExpense(Expense expense){
        if(expense.getPrice()<=0){
            throw new IllegalArgumentException("Amount should be greater than 0");
        }

         return expenseRepository.save(expense);
    }

    public List<Expense> getAll(){
        return expenseRepository.findAll();
    }

    public Expense getExpenseById(Long myid){
        return expenseRepository.findById(myid).orElseThrow(() -> new ResourceNotFoundException("Expense not found"));
    }

    public Expense updateExpense(Long myid,Expense newexpense){

        Expense oldexpense= expenseRepository.findById(myid).orElseThrow(()-> new ResourceNotFoundException("Entry not found"));

        if(newexpense.getDescription()!=null && !newexpense.getDescription().isEmpty()){
            oldexpense.setDescription(newexpense.getDescription());
        }
        if(newexpense.getPrice()!=null){
            oldexpense.setPrice(newexpense.getPrice());
        }
        return expenseRepository.save(oldexpense);
    }

    public void deleteExpense(Long myid){
        Expense oldexpense=expenseRepository.findById(myid).orElseThrow(()-> new ResourceNotFoundException("Expense not found"));

        expenseRepository.deleteById(myid);

    }

    public double getSummary(){
        return expenseRepository.findAll()
                .stream()
                .mapToDouble(Expense::getPrice)
                .sum();
    }

    public double getMonthlySummary(int month){

        YearMonth yearMonth = YearMonth.of(LocalDateTime.now().getYear(),month);

        List<Expense> expenses =expenseRepository.findByDateBetween(
                yearMonth.atDay(1),
                yearMonth.atEndOfMonth()
        );

        return expenses.stream()
                .mapToDouble(Expense::getPrice)
                .sum();
    }




}
