package org.gilroycoalition.community_site.signup.repositories;

import org.gilroycoalition.community_site.signup.models.SignUp;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SignUpRepository extends JpaRepository<SignUp, Long> {
}

