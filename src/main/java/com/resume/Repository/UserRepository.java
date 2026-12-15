
package com.resume.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.resume.Model.User;

public interface UserRepository extends JpaRepository<User, Integer> {

    User findByEmail(String email);

    boolean existsByEmail(String email);
}
