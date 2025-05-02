package com.example.matchashop.controller;

import com.example.matchashop.model.Order;
import com.example.matchashop.model.Product;
import com.example.matchashop.service.OrderService;
import com.example.matchashop.service.ProductService;
import com.example.matchashop.service.RecommendationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Controller สำหรับหน้าเว็บ Thymeleaf ทั้งหมด
 */
@Controller
public class WebController {

    private final ProductService productService;
    private final OrderService orderService;
    private final RecommendationService recommendationService;

    public WebController(ProductService productService,
            OrderService orderService,
            RecommendationService recommendationService) {
        this.productService = productService;
        this.orderService = orderService;
        this.recommendationService = recommendationService;
    }

    /**
     * หน้าหลัก - แสดงสินค้าแนะนำ
     */
    @GetMapping("/")
    public String home(Model model) {
        List<Product> recommendedProducts = recommendationService.getTopSellingProducts(1);
        if (!recommendedProducts.isEmpty()) {
            model.addAttribute("product", recommendedProducts.get(0));
        }
        return "index";
    }

    /**
     * หน้าเมนูสินค้า
     */
    @GetMapping("/menu")
    public String menu(Model model) {
        List<Product> allProducts = productService.getAllProducts();
        model.addAttribute("products", allProducts);

        // ดึงหมวดหมู่ทั้งหมด
        Set<String> categories = allProducts.stream()
                .map(Product::getCategory)
                .collect(Collectors.toSet());
        model.addAttribute("categories", categories);

        return "menu";
    }

    /**
     * กรองสินค้าตามหมวดหมู่
     */
    @GetMapping("/menu/category/{category}")
    public String menuByCategory(@PathVariable String category, Model model) {
        List<Product> products = productService.getProductsByCategory(category);
        model.addAttribute("products", products);
        model.addAttribute("selectedCategory", category);

        // ดึงหมวดหมู่ทั้งหมด
        List<Product> allProducts = productService.getAllProducts();
        Set<String> categories = allProducts.stream()
                .map(Product::getCategory)
                .collect(Collectors.toSet());
        model.addAttribute("categories", categories);

        return "menu";
    }

    /**
     * หน้ารายละเอียดสินค้า
     */
    @GetMapping("/product/{id}")
    public String productDetail(@PathVariable Long id, Model model) {
        productService.getProductById(id).ifPresent(product -> {
            model.addAttribute("product", product);

            // ดึงสินค้าที่คล้ายกัน
            List<Product> similarProducts = recommendationService.getSimilarProducts(id);
            model.addAttribute("similarProducts", similarProducts);
        });

        return "product-detail";
    }

    /**
     * หน้าตะกร้าสินค้า
     */
    @GetMapping("/cart")
    public String cart() {
        return "cart";
    }

    /**
     * หน้าเช็คเอาท์
     */
    @GetMapping("/checkout")
    public String checkout() {
        return "checkout";
    }

    /**
     * สร้างคำสั่งซื้อใหม่
     */
    @PostMapping("/checkout")
    public String processCheckout(@ModelAttribute Order order) {
        try {
            Order createdOrder = orderService.createOrder(order);
            return "redirect:/confirmation/" + createdOrder.getId();
        } catch (Exception e) {
            // ในกรณีที่มีข้อผิดพลาด ให้กลับไปยังหน้าเช็คเอาท์
            return "redirect:/checkout?error=" + e.getMessage();
        }
    }

    /**
     * หน้ายืนยันการสั่งซื้อ
     */
    @GetMapping("/confirmation/{orderId}")
    public String confirmation(@PathVariable Long orderId, Model model) {
        orderService.getOrderById(orderId).ifPresent(order -> {
            model.addAttribute("order", order);
        });

        return "confirmation";
    }
}