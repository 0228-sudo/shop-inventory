package com.example.shop;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/products")
    public String index(Model model) {
        List<Product> products = productRepository.findAll();
        model.addAttribute("products", products);
        return "products";
    }

    @PostMapping("/products/add")
    public String add(@ModelAttribute Product product) {
        productRepository.save(product);
        return "redirect:/products";
    }

    @PostMapping("/products/update/{id}")
    public String update(@PathVariable int id,
                         @RequestParam int stock) {
        Product product = productRepository.findById(id).orElseThrow();
        product.setStock(stock);
        productRepository.save(product);
        return "redirect:/products";
    }

    @GetMapping("/products/delete/{id}")
    public String delete(@PathVariable int id) {
        productRepository.deleteById(id);
        return "redirect:/products";
    }
}