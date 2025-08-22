package com.springBoot.springBootWithH2DB.User.Repository;

import com.springBoot.springBootWithH2DB.User.Entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsersDetailRepository extends JpaRepository<Users, Long> {

    Optional<Users> findByUsername(String username);
}
