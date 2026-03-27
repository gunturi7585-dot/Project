package com.alpharecon.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.alpharecon.entity.UserRecord;

public interface UserRepository extends JpaRepository<UserRecord, Long> {
    boolean existsByEmailIgnoreCase(String email);
    boolean existsByEmailIgnoreCaseAndIdNot(String email, Long id);
}