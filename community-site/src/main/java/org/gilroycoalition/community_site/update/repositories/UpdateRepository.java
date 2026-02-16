package org.gilroycoalition.community_site.update.repositories;

import org.gilroycoalition.community_site.update.models.Update;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UpdateRepository
        extends JpaRepository<Update, Long> {

    List<Update> findAllByOrderByPinnedDescCreatedAtDesc();
}
