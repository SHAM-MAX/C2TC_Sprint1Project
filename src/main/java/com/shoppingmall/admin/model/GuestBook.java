package com.shoppingmall.admin.model;

import java.time.LocalDateTime;

public class GuestBook {

    private int guestId;
    private String name;
    private String message;
    private int rating;              // ✅ REQUIRED
    private LocalDateTime createdAt; // ✅ REQUIRED

    public GuestBook() {}

    public int getGuestId() {
        return guestId;
    }

    public void setGuestId(int guestId) {
        this.guestId = guestId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    // ✅ THIS IS WHAT FIXES YOUR ERROR
    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
