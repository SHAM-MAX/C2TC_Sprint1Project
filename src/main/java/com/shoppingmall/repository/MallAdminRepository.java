package com.shoppingmall.repository;

import com.shoppingmall.admin.model.MallAdmin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MallAdminRepository extends JpaRepository<MallAdmin, Long> {

    Optional<MallAdmin> findByUsername(String username);
}


