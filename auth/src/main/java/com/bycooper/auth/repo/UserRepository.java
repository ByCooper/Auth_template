package com.bycooper.auth.repo;

import com.bycooper.auth.model.Userauth;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Userauth, Long> {
    Optional<Userauth> findByEmail(String email);
}
