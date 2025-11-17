package com.trishala.ecommerceApplication.repository;

import com.trishala.ecommerceApplication.dto.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}
