package com.shoppingmall.admin.dao;

import java.util.List;

import com.shoppingmall.admin.model.Category;
import com.shoppingmall.admin.model.GuestBook;
import com.shoppingmall.admin.model.Notification;
import com.shoppingmall.admin.model.Shop;
import com.shoppingmall.admin.model.User;

public interface AdminDao {

    // ================= AUTH =================
    User findAdminByUsername(String username);

    // ================= SHOPS =================
    List<Shop> getPendingShops();
    List<Shop> getApprovedShops();

    void approveShop(int shopId);
    void rejectShop(int shopId);
    void deleteShop(int shopId);
    

    int countActiveShops();
    int countPendingRequests();
    int countCustomers();
    int countGuestReviews();

    // ================= CATEGORIES =================
    void addCategory(Category category);
    void updateCategory(Category category);
    void deleteCategory(int categoryId);
    List<Category> getAllCategories();

    // ================= GUEST BOOK =================
    List<GuestBook> getAllGuestMessages();
    void deleteGuestMessage(int guestId);

    // ================= NOTIFICATIONS =================
    int sendNotification(Notification notification);
    List<Notification> getAllNotifications();
}
