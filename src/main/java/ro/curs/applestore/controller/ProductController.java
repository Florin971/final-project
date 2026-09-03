package ro.curs.applestore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ro.curs.applestore.service.ProductService;
import ro.curs.applestore.service.CategoryService;

@Controller
public class ProductController {
    private final ProductService productService;
    private final CategoryService categoryService;

    public ProductController(ProductService productService, CategoryService categoryService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }
    @GetMapping("/")
    public String home() {
        return "redirect:/products";
    }
    @GetMapping("/products")
    public String list(@RequestParam(required = false) String q, Model model) {
        model.addAttribute("products", productService.search(q));
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("q", q);
        return "products/list";
    }
}
