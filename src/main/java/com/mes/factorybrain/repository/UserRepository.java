package com.mes.factorybrain.repository;

import com.mes.factorybrain.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmployeeCode(String employeeCode);
    boolean existsByUsername(String username);
    boolean existsByEmployeeCode(String employeeCode);
}
