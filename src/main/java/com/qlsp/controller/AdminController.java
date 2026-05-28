package com.qlsp.controller;

import com.qlsp.model.Product;
import com.qlsp.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class AdminController {
    private final ProductService productService;
    public AdminController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/admin")
    public String showAdminPage(@RequestParam(required = false) String quantitySort, Model model) {
        model.addAttribute("products", getProductsForAdmin(quantitySort));
        model.addAttribute("newProduct", new Product());
        model.addAttribute("quantitySort", quantitySort);
        return "admin";
    }

    @PostMapping("/admin/products/add")
    public String addProduct(@ModelAttribute Product product, RedirectAttributes redirectAttributes) {
        if (!isValid(product)) {
            redirectAttributes.addFlashAttribute("error", "So luong phai >= 0 va gia phai > 0.");
            return "redirect:/admin";
        }

        productService.add(product);
        redirectAttributes.addFlashAttribute("success", "Them san pham thanh cong.");
        return "redirect:/admin";
    }

    @GetMapping("/admin/products/edit/{id}")
    public String showEditForm(@PathVariable Long id, @RequestParam(required = false) String quantitySort, Model model, RedirectAttributes redirectAttributes) {
        Product product = productService.findById(id).orElse(null);
        if (product == null) {
            redirectAttributes.addFlashAttribute("error", "Khong tim thay san pham can sua.");
            return "redirect:/admin";
        }

        model.addAttribute("products", getProductsForAdmin(quantitySort));
        model.addAttribute("newProduct", new Product());
        model.addAttribute("editProduct", product);
        model.addAttribute("quantitySort", quantitySort);
        return "admin";
    }

    @PostMapping("/admin/products/update")
    public String updateProduct(@ModelAttribute Product product, RedirectAttributes redirectAttributes) {
        if (!isValid(product)) {
            redirectAttributes.addFlashAttribute("error", "So luong phai >= 0 va gia phai > 0.");
            return "redirect:/admin/products/edit/" + product.getId();
        }

        boolean updated = productService.update(product);
        redirectAttributes.addFlashAttribute(
                updated ? "success" : "error",
                updated ? "Cap nhat san pham thanh cong." : "Khong tim thay san pham can sua."
        );
        return "redirect:/admin";
    }

    @GetMapping("/admin/products/delete/{id}")
    public String deleteProduct(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        boolean deleted = productService.delete(id);
        redirectAttributes.addFlashAttribute(
                deleted ? "success" : "error",
                deleted ? "Xoa san pham thanh cong." : "Khong tim thay san pham can xoa."
        );
        return "redirect:/admin";
    }

    private List<Product> getProductsForAdmin(String quantitySort) {
        if ("asc".equalsIgnoreCase(quantitySort) || "desc".equalsIgnoreCase(quantitySort)) {
            return productService.sortByQuantity(quantitySort);
        }

        return productService.findAll();
    }

    private boolean isValid(Product product) {
        return product.getQuantity() >= 0 && product.getPrice() > 0;
    }
}