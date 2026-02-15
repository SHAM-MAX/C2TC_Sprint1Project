package com.shoppingmall.admin.service;

import com.shoppingmall.admin.dao.AdminDao;
import com.shoppingmall.admin.model.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminServiceImpl implements AdminService {

    private final AdminDao adminDao;

    public AdminServiceImpl(AdminDao adminDao) {
        this.adminDao = adminDao;
    }

    // ================= AUTH =================

    @Override
    public User login(String username, String password) {
        User admin = adminDao.findAdminByUsername(username);

        if (admin == null) {
            throw new RuntimeException("Admin not found");
        }

        if (!admin.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        return admin;
    }

    // ================= SHOPS =================

    @Override
    public List<Shop> viewPendingShops() {
        return adminDao.getPendingShops();
    }

    @Override
    public List<Shop> viewApprovedShops() {
        return adminDao.getApprovedShops();
    }

    @Override
    public void approveShop(int shopId) {
        adminDao.approveShop(shopId);
    }

    @Override
    public void rejectShop(int shopId) {
        adminDao.rejectShop(shopId);
    }
    
    @Override
    public void deleteShop(int shopId) {
        adminDao.deleteShop(shopId);
    }


    // ================= DASHBOARD =================

    @Override
    public DashboardSummary getDashboardSummary() {

        DashboardSummary summary = new DashboardSummary();

        summary.setActiveShops(adminDao.countActiveShops());
        summary.setPendingRequests(adminDao.countPendingRequests());
        summary.setCustomers(adminDao.countCustomers());
        summary.setGuestReviews(adminDao.countGuestReviews());

        return summary;
    }


    // ================= CATEGORY =================

    @Override
    public void addCategory(Category category) {
        adminDao.addCategory(category);
    }

    @Override
    public void updateCategory(Category category) {
        adminDao.updateCategory(category);
    }

    @Override
    public void deleteCategory(int categoryId) {
        adminDao.deleteCategory(categoryId);
    }

    @Override
    public List<Category> viewAllCategories() {
        return adminDao.getAllCategories();
    }

    // ================= GUEST BOOK =================

    @Override
    public List<GuestBook> viewGuestMessages() {
        return adminDao.getAllGuestMessages();
    }

    @Override
    public void removeGuestMessage(int guestId) {
        adminDao.deleteGuestMessage(guestId);
    }

    // ================= NOTIFICATIONS =================

    @Override
    public int sendNotification(Notification notification) {
        return adminDao.sendNotification(notification);
    }

    @Override
    public List<Notification> viewNotifications() {
        return adminDao.getAllNotifications();
    }
}
