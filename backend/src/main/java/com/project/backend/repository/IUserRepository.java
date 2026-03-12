package com.project.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.backend.entity.User;

public interface IUserRepository extends JpaRepository<User, Integer> {

}
