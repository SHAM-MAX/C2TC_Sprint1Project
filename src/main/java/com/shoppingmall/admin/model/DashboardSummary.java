package com.shoppingmall.admin.model;

public class DashboardSummary {

    private int activeShops;
    private int pendingRequests;
    private int customers;
    private int guestReviews;

    public int getActiveShops() {
        return activeShops;
    }

    public void setActiveShops(int activeShops) {
        this.activeShops = activeShops;
    }

    public int getPendingRequests() {
        return pendingRequests;
    }

    public void setPendingRequests(int pendingRequests) {
        this.pendingRequests = pendingRequests;
    }

    public int getCustomers() {
        return customers;
    }

    public void setCustomers(int customers) {
        this.customers = customers;
    }

    public int getGuestReviews() {
        return guestReviews;
    }

    public void setGuestReviews(int guestReviews) {
        this.guestReviews = guestReviews;
    }
}
