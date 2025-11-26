package com.example.hotelManagement.repository;
import com.example.hotelManagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<User, Long> {}
