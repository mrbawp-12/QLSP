package com.qlsp.controller;

import com.qlsp.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {
    private final ProductService productService;

    public UserController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/user")
    public String showUserPage(@RequestParam(defaultValue = "") String keyword, @RequestParam(required = false) String priceSort, Model model) {
        model.addAttribute("products", productService.searchByNameAndSortByPrice(keyword, priceSort));
        model.addAttribute("keyword", keyword);
        model.addAttribute("priceSort", priceSort);
        return "user";
    }
}