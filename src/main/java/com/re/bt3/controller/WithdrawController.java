package com.re.bt3.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.re.bt3.dto.WithdrawRequestDTO;

@Controller
public class WithdrawController {

    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("withdrawRequest", new WithdrawRequestDTO());
        return "withdraw";
    }

    @PostMapping("/withdraw")
    public String withdraw(@Valid @ModelAttribute("withdrawRequest") WithdrawRequestDTO withdrawRequest,
                           BindingResult bindingResult,
                           Model model) {
        if (bindingResult.hasErrors()) {
            return "withdraw";
        }

        model.addAttribute("successMessage", "Yeu cau rut tien hop le");
        return "withdraw";
    }
}
