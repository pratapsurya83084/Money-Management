package com.monenyManager.moneyManager.controllers;


import com.monenyManager.moneyManager.dtos.ExpenseDto;
import com.monenyManager.moneyManager.dtos.IncomeDto;
import com.monenyManager.moneyManager.services.IncomeService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Controller
@AllArgsConstructor
//@RequiredArgsConstructor
@RequestMapping("/income")
public class IncomeController {

    private final IncomeService incomeService;

    @PostMapping("/save-income")
    public ResponseEntity<IncomeDto> CreateExpense(@RequestBody IncomeDto incomeDto){
        IncomeDto expense = incomeService.addExpense(incomeDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(expense);
    }

    @GetMapping("/getcurrent-month-income")
    public ResponseEntity<List<IncomeDto>> getListOfExpenseOfCurrentUser(){
        List<IncomeDto> incomeList = incomeService.getCurrentMonthExpenseOfcurrentUser();
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(incomeList);
    }

    @DeleteMapping("/delete-income/{id}")
     public ResponseEntity<Void> deleteIncomeByid(@PathVariable Long id){
        incomeService.IncomeDeleteByid(id);
       return   ResponseEntity.noContent().build();
    }

    @GetMapping("/top-five-income")
    public ResponseEntity<List<IncomeDto>>  TopFiveExpenseByProfileId(){
        List<IncomeDto>  expenseList = incomeService.findTop5ByProfileId();
        return ResponseEntity.ok(expenseList);
    }

    @GetMapping("/get-total-income")
    public ResponseEntity<BigDecimal> TotalExpense(){
        BigDecimal totalIncome = incomeService.findTtoalIncomeByprofileID();
        return ResponseEntity.ok(totalIncome);
    }

}
