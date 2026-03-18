package com.tajiriecommerce.store.repositories;

import com.tajiriecommerce.store.entities.Profile;
import org.springframework.data.repository.CrudRepository;

public interface ProfileRepository extends CrudRepository<Profile, Long> {
}