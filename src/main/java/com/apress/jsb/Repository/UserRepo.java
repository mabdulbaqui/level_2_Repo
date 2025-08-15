package com.apress.jsb.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.apress.jsb.Entity.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User , Long> {
}
