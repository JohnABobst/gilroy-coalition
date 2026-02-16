package org.gilroycoalition.community_site.page.repositories;

import org.gilroycoalition.community_site.page.models.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PageRepository extends JpaRepository<Page, Long> {
    Optional<Page> findBySlug(String slug);
}