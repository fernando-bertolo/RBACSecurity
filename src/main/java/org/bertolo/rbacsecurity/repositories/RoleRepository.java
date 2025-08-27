package org.bertolo.rbacsecurity.repositories;

import org.bertolo.rbacsecurity.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
}
