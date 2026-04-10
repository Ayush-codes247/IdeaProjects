package com.ayush;

import org.apache.catalina.User;

public interface UserRepo extends JpaRepository<User, Long> {
}
