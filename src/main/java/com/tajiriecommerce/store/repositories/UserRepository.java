package com.tajiriecommerce.store.repositories;

import com.tajiriecommerce.store.entities.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {
}
