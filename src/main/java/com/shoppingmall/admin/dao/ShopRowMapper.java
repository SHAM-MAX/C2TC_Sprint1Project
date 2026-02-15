package com.shoppingmall.admin.dao;

import com.shoppingmall.admin.model.Shop;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ShopRowMapper implements RowMapper<Shop> {

    @Override
    public Shop mapRow(ResultSet rs, int rowNum) throws SQLException {
        Shop shop = new Shop();
        shop.setShopId(rs.getInt("shop_id"));
        shop.setShopName(rs.getString("shop_name"));
        shop.setShopCategory(rs.getString("shop_category"));
        shop.setShopOwnerName(rs.getString("shop_owner_name"));
        shop.setShopStatus(rs.getString("shop_status"));
        shop.setLeaseStatus(rs.getString("lease_status"));
        return shop;
    }
}
