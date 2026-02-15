package com.shoppingmall.admin.controller;

import com.shoppingmall.admin.model.*;
import com.shoppingmall.admin.service.AdminService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "http://localhost:4200")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // ================= DASHBOARD =================
    @GetMapping("/dashboard/summary")
    public DashboardSummary getDashboardSummary() {
        return adminService.getDashboardSummary();
    }

    // ================= SHOPS =================
    @GetMapping("/shops/pending")
    public List<Shop> viewPendingShops() {
        return adminService.viewPendingShops();
    }

    @GetMapping("/shops/active")
    public List<Shop> viewActiveShops() {
        return adminService.viewApprovedShops();
    }

    @PutMapping("/shops/approve/{shopId}")
    public ResponseEntity<Void> approveShop(@PathVariable int shopId) {
        adminService.approveShop(shopId);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/shops/reject/{shopId}")
    public ResponseEntity<Void> rejectShop(@PathVariable int shopId) {
        adminService.rejectShop(shopId);
        return ResponseEntity.ok().build();
    }
    
    @DeleteMapping("/shops/{shopId}")
    public ResponseEntity<Void> deleteShop(@PathVariable int shopId) {
        adminService.deleteShop(shopId);
        return ResponseEntity.noContent().build();
    }


    // ================= CATEGORY =================

    // return created category for instant UI update
    @PostMapping("/categories")
    public ResponseEntity<Category> addCategory(@RequestBody Category category) {
        adminService.addCategory(category);
        return ResponseEntity.ok(category);
    }

    // return updated category
    @PutMapping("/categories/{categoryId}")
    public ResponseEntity<Category> updateCategory(
            @PathVariable int categoryId,
            @RequestBody Category category) {

        category.setCategoryId(categoryId);
        adminService.updateCategory(category);
        return ResponseEntity.ok(category);
    }

    @DeleteMapping("/categories/{categoryId}")
    public ResponseEntity<Void> deleteCategory(@PathVariable int categoryId) {
        adminService.deleteCategory(categoryId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/categories")
    public List<Category> viewCategories() {
        return adminService.viewAllCategories();
    }

    // ================= GUEST BOOK =================
    @GetMapping("/guestbook")
    public List<GuestBook> viewGuestBook() {
        return adminService.viewGuestMessages();
    }

    @DeleteMapping("/guestbook/{guestId}")
    public ResponseEntity<Void> deleteGuestMessage(@PathVariable int guestId) {
        adminService.removeGuestMessage(guestId);
        return ResponseEntity.ok().build();
    }

    // ================= NOTIFICATIONS =================

    // return created notification (important for frontend)
    @PostMapping("/notifications")
    public ResponseEntity<Notification> sendNotification(
            @RequestBody Notification notification) {

        adminService.sendNotification(notification);
        return ResponseEntity.ok(notification);
    }

    @GetMapping("/notifications")
    public List<Notification> viewNotifications() {
        return adminService.viewNotifications();
    }
}
