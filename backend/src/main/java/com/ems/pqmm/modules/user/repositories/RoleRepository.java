package com.ems.pqmm.modules.user.repositories;
import org.springframework.stereotype.Repository;

import com.ems.pqmm.domain.entities.Role;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
    
}
