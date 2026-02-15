package com.shoppingmall.admin.service;

import com.shoppingmall.admin.model.*;
import java.util.List;

public interface AdminService {

    User login(String username, String password);

    List<Shop> viewPendingShops();
    List<Shop> viewApprovedShops();

    DashboardSummary getDashboardSummary();

    void approveShop(int shopId);
    void rejectShop(int shopId);
    void deleteShop(int shopId);
    
    


    // CATEGORY
    void addCategory(Category category);
    void updateCategory(Category category);
    void deleteCategory(int categoryId);
    List<Category> viewAllCategories();

    // GUEST BOOK
    List<GuestBook> viewGuestMessages();
    void removeGuestMessage(int guestId);

    // NOTIFICATIONS
    int sendNotification(Notification notification);
    List<Notification> viewNotifications();
}
