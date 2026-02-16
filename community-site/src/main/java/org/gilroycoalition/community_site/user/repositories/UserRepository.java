package org.gilroycoalition.community_site.user.repositories;

import org.gilroycoalition.community_site.user.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}
