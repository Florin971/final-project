package ro.curs.applestore.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ro.curs.applestore.dto.ProductForm;
import ro.curs.applestore.service.CategoryService;
import ro.curs.applestore.service.ProductService;



@Controller
@RequestMapping("/admin/products")
public class AdminProductController {
    private final ProductService productService;
    private final CategoryService categoryService;

    public AdminProductController(ProductService productService, CategoryService categoryService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("products", productService.findAll());
        return "admin/products";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("productForm", new ProductForm());
        model.addAttribute("categories", categoryService.findAll());
        return "admin/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("productForm") ProductForm form,
                         BindingResult errors,
                         Model model,
                         RedirectAttributes flash) {
        if (errors.hasErrors()) {
            model.addAttribute("categories", categoryService.findAll());
            return "admin/form";
        }
        productService.create(form);
        flash.addFlashAttribute("message", "Product added successfully");
        return "redirect:/admin/products";
    }
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("productForm", ProductForm.from(productService.findById(id)));
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("productId", id);
        return "admin/form";
    }
    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("productForm") ProductForm form,
                         BindingResult errors,
                         Model model,
                         RedirectAttributes flash) {
        if (errors.hasErrors()) {
            model.addAttribute("categories", categoryService.findAll());
            model.addAttribute("productId", id);
            return "admin/form";
        }
        productService.update(id, form);
        flash.addFlashAttribute("message", "Product updated successfully.");
        return "redirect:/admin/products";
    }
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes flash) {
        productService.delete(id);
        flash.addFlashAttribute("message", "Product deleted.");
        return "redirect:/admin/products";
    }

}
