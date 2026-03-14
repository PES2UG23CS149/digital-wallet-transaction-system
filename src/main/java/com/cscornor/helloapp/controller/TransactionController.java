package com.cscornor.helloapp.controller;

import com.cscornor.helloapp.model.Transaction;
import com.cscornor.helloapp.service.TransactionService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service){
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model){
        model.addAttribute("transactions", service.getAll());
        return "index";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Transaction transaction, Model model){

        try{
            service.save(transaction);
        }catch(RuntimeException e){
            model.addAttribute("error", e.getMessage());
            model.addAttribute("transactions", service.getAll());
            return "index";
        }

        return "redirect:/";
    }
}