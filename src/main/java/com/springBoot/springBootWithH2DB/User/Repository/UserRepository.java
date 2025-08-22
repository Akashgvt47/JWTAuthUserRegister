package com.springBoot.springBootWithH2DB.User.Repository;

import com.springBoot.springBootWithH2DB.User.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
}

