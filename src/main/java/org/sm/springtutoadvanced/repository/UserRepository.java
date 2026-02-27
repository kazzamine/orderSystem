package org.sm.springtutoadvanced.repository;

import org.sm.springtutoadvanced.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
       Optional<User> findByUsername(String username);

}
