package com.example.Hansond_06;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/templates/products")
public class ProductController {

    @GetMapping
    public String showListProduct() {
        return "products/list";
    }

    @GetMapping("/add")
    public String showAddFormProduct(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", Category.values());
        return "products/form";
    }

    @PostMapping("/save")
    public String saveProduct(@ModelAttribute Product product, RedirectAttributes redirectAttributes) {

        System.out.println("Saved product data :");
        System.out.println("- " + product.getId());
        System.out.println("- " + product.getName());
        System.out.println("- " + product.getPrices());
        System.out.println("- " + product.getStock());
        System.out.println("- " + product.getDescription());
        System.out.println("- " + product.getActive());
        System.out.println("- " + product.getCategory());

        redirectAttributes.addFlashAttribute("message", "Product saved successfully");

        return "redirect:/products";
    }
}