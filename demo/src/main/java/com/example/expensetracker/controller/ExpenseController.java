package com.example.expensetracker.controller;
import org.springframework.ui.Model;

import com.example.expensetracker.model.Expense;
import com.example.expensetracker.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {
    @Autowired
    private ExpenseService expenseService;

    @GetMapping
    public List<Expense> getAllExpenses() {
        return expenseService.getAllExpenses();
    }

    @GetMapping("/{id}")
    public Expense getExpenseById(@PathVariable Long id) {
        return expenseService.getExpenseById(id);
    }

    @PostMapping
    public Expense addExpense(@RequestBody Expense expense) {
        return expenseService.addExpense(expense);
    }

    @PutMapping("/{id}")
    public Expense updateExpense(@PathVariable Long id, @RequestBody Expense expense) {
        return expenseService.updateExpense(id, expense);
    }

    @DeleteMapping("/{id}")
    public void deleteExpense(@PathVariable Long id) {
        expenseService.deleteExpense(id);
    }

    @PostMapping("/expenses")
public String addExpenseFromForm(@ModelAttribute Expense expense) {
    expenseService.addExpense(expense);
    return "redirect:/expenses"; // Redirect to the list of expenses
}

@GetMapping("/add-expense")
public String showAddExpenseForm(Model model) {
    model.addAttribute("expense", new Expense());
    return "index"; // The name of the HTML file in `src/main/resources/templates`
}

@Controller
public class TestController {

    @GetMapping("/test")
    public String testPage() {
        return "test";  // Make sure this matches the name of your HTML template
    }
}




}
