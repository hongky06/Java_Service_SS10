package org.example.session10_baitap02.reposity;

import org.example.session10_baitap02.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
