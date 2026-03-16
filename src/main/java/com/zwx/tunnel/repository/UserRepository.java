package com.zwx.tunnel.repository;

import com.zwx.tunnel.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
