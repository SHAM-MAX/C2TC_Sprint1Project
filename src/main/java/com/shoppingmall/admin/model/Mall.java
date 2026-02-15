package com.shoppingmall.admin.model;

public class Mall {

    private int mallId;
    private String mallName;
    private String location;
    private MallAdmin mallAdmin;

    public Mall() {}

    public int getMallId() {
        return mallId;
    }
    
    public void setMallId(int mallId) {
        this.mallId = mallId;
    }

    public String getMallName() {
        return mallName;
    }

    public void setMallName(String mallName) {
        this.mallName = mallName;
    }

    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }

    public MallAdmin getMallAdmin() {
        return mallAdmin;
    }

    public void setMallAdmin(MallAdmin mallAdmin) {
        this.mallAdmin = mallAdmin;
    }
}
