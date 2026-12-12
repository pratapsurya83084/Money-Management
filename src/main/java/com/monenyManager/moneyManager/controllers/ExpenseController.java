package com.monenyManager.moneyManager.controllers;

import com.monenyManager.moneyManager.dtos.ExpenseDto;
import com.monenyManager.moneyManager.services.ExpenseService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Controller
@AllArgsConstructor
//@RequiredArgsConstructor
@RequestMapping("/expense")
public class ExpenseController {

    private final ExpenseService expenseService;

    @PostMapping("/save-expense")
    public ResponseEntity<ExpenseDto> CreateExpense(@RequestBody ExpenseDto expenseDto){
        ExpenseDto expense = expenseService.addExpense(expenseDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(expense);
    }

    @GetMapping("/getcurrent-month-expense")
    public ResponseEntity<List<ExpenseDto>> getListOfExpenseOfCurrentUser(){
        List<ExpenseDto> expenseList = expenseService.getCurrentMonthExpenseOfcurrentUser();
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(expenseList);
    }

    @DeleteMapping("/delete-expense/{id}")
    public ResponseEntity<Void> deleteIncomeByid(@PathVariable Long id){
        expenseService.ExpenseDeleteByid(id);
        return ResponseEntity.noContent().build(); // nothing return , only success with 204 status codee.
    }

    @GetMapping("/top-five-expense")
    public ResponseEntity<List<ExpenseDto>>  TopFiveExpenseByProfileId(){
       List<ExpenseDto>  expenseList = expenseService.findTop5ByProfileId();
      return ResponseEntity.ok(expenseList);
    }

    @GetMapping("/get-total-expense")
    public ResponseEntity<BigDecimal> TotalExpense(){
        BigDecimal totalExpense = expenseService.findTtoalExpenseByprofileID();
        return ResponseEntity.ok(totalExpense);
    }

     @PostMapping("/getexpense-daily")  // this Service is used inside NotificationService
   public ResponseEntity<List<ExpenseDto>> getUserExpenseOnDate(@RequestBody Long profileId ,@RequestBody LocalDate Date){
      List<ExpenseDto> list =  expenseService.findExpenseByProfielIdandDate(profileId,Date);
     return ResponseEntity.status(HttpStatus.resolve(200)).body(list);
    }

}
