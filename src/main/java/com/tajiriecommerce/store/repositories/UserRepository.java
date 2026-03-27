package com.tajiriecommerce.store.repositories;

import com.tajiriecommerce.store.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    Object findUserByNameIs(String name);
}
