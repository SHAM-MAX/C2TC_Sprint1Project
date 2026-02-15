package com.shoppingmall.admin.dao;

import com.shoppingmall.admin.model.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Repository
public class AdminDaoImpl implements AdminDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // ===================== SHOPS =====================

    @Override
    public List<Shop> getPendingShops() {
        String sql = """
            SELECT shop_id, shop_name, shop_category, shop_owner_name, shop_status, lease_status
            FROM shops
            WHERE shop_status = 'PENDING'
        """;
        return jdbcTemplate.query(sql, shopRowMapper);
    }

    @Override
    public List<Shop> getApprovedShops() {
        String sql = """
            SELECT shop_id, shop_name, shop_category, shop_owner_name, shop_status, lease_status
            FROM shops
            WHERE shop_status = 'APPROVED'
        """;
        return jdbcTemplate.query(sql, shopRowMapper);
    }

    @Override
    public void approveShop(int shopId) {
        jdbcTemplate.update(
            "UPDATE shops SET shop_status = 'APPROVED' WHERE shop_id = ?",
            shopId
        );
    }

    @Override
    public void rejectShop(int shopId) {
        jdbcTemplate.update(
            "UPDATE shops SET shop_status = 'REJECTED' WHERE shop_id = ?",
            shopId
        );
    }
    
    @Override
    public void deleteShop(int shopId) {
        jdbcTemplate.update(
            "DELETE FROM shops WHERE shop_id = ?",
            shopId
        );
    }



    // ===================== CATEGORIES =====================

    @Override
    public void addCategory(Category c) {
        jdbcTemplate.update(
            "INSERT INTO categories (category_name, description) VALUES (?, ?)",
            c.getCategoryName(),
            c.getDescription()
        );
    }

    @Override
    public void updateCategory(Category c) {
        jdbcTemplate.update(
            "UPDATE categories SET category_name = ?, description = ? WHERE category_id = ?",
            c.getCategoryName(),
            c.getDescription(),
            c.getCategoryId()
        );
    }

    @Override
    public void deleteCategory(int categoryId) {
        jdbcTemplate.update(
            "DELETE FROM categories WHERE category_id = ?",
            categoryId
        );
    }

    @Override
    public List<Category> getAllCategories() {
        String sql = """
            SELECT category_id, category_name, description
            FROM categories
        """;
        return jdbcTemplate.query(sql, categoryRowMapper);
    }

    // ===================== GUEST BOOK =====================

    @Override
    public List<GuestBook> getAllGuestMessages() {
        String sql = """
            SELECT guest_id, name, message, rating, created_at
            FROM guest_book
            ORDER BY created_at DESC
        """;
        return jdbcTemplate.query(sql, guestBookRowMapper);
    }

    @Override
    public void deleteGuestMessage(int guestId) {
        jdbcTemplate.update(
            "DELETE FROM guest_book WHERE guest_id = ?",
            guestId
        );
    }

    // ===================== NOTIFICATIONS =====================

    @Override
    public int sendNotification(Notification n) {
        String sql = """
            INSERT INTO notifications (shop_id, title, message, type, created_at)
            VALUES (?, ?, ?, ?, NOW())
        """;

        return jdbcTemplate.update(
            sql,
            n.getShopId(),
            n.getTitle(),
            n.getMessage(),
            n.getType()
        );
    }
    
    @Override
    public List<Notification> getAllNotifications() {
        String sql = """
            SELECT notification_id, shop_id, title, message, type, created_at
            FROM notifications
            ORDER BY created_at DESC
        """;
        return jdbcTemplate.query(sql, notificationRowMapper);
    }

    // ===================== DASHBOARD COUNTS =====================

    @Override
    public int countActiveShops() {
        return jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM shops WHERE shop_status = 'APPROVED'",
            Integer.class
        );
    }

    @Override
    public int countPendingRequests() {
        return jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM shops WHERE shop_status = 'PENDING'",
            Integer.class
        );
    }

    @Override
    public int countCustomers() {
        return jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM users WHERE role = 'CUSTOMER'",
            Integer.class
        );
    }

    @Override
    public int countGuestReviews() {
        return jdbcTemplate.queryForObject(
            "SELECT COUNT(*) FROM guest_book",
            Integer.class
        );
    }
    
    // ===================== LOGIN =====================

    @Override
    public User findAdminByUsername(String username) {
        String sql = """
            SELECT user_id, username, password, role, status
            FROM mall_admin
            WHERE username = ?
        """;
        return jdbcTemplate.queryForObject(sql, userRowMapper, username);
    }

    // ===================== ROW MAPPERS =====================

    private final RowMapper<Shop> shopRowMapper = (rs, rowNum) -> {
        Shop s = new Shop();
        s.setShopId(rs.getInt("shop_id"));
        s.setShopName(rs.getString("shop_name"));
        s.setShopCategory(rs.getString("shop_category"));
        s.setShopOwnerName(rs.getString("shop_owner_name"));
        s.setShopStatus(rs.getString("shop_status"));
        s.setLeaseStatus(rs.getString("lease_status"));
        return s;
    };

    private final RowMapper<Category> categoryRowMapper = (rs, rowNum) -> {
        Category c = new Category();
        c.setCategoryId(rs.getInt("category_id"));
        c.setCategoryName(rs.getString("category_name"));
        c.setDescription(rs.getString("description"));
        return c;
    };

    private final RowMapper<GuestBook> guestBookRowMapper = (rs, rowNum) -> {
        GuestBook g = new GuestBook();
        g.setGuestId(rs.getInt("guest_id"));
        g.setName(rs.getString("name"));
        g.setMessage(rs.getString("message"));
        g.setRating(rs.getInt("rating"));
        g.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return g;
    };

    private final RowMapper<Notification> notificationRowMapper = (rs, rowNum) -> {
        Notification n = new Notification();
        n.setNotificationId(rs.getInt("notification_id"));
        n.setShopId(rs.getInt("shop_id"));
        n.setTitle(rs.getString("title"));
        n.setMessage(rs.getString("message"));
        n.setType(rs.getString("type"));
        n.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return n;
    };

    private final RowMapper<User> userRowMapper = (rs, rowNum) -> {
        User u = new User();
        u.setUserId(rs.getInt("user_id"));
        u.setUsername(rs.getString("username"));
        u.setPassword(rs.getString("password"));
        u.setRole(rs.getString("role"));
        u.setStatus(rs.getString("status"));
        return u;
    };
}
