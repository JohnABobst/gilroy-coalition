package org.gilroycoalition.community_site.page.services;

import org.gilroycoalition.community_site.page.models.Page;
import org.gilroycoalition.community_site.page.repositories.PageRepository;
import org.springframework.stereotype.Service;

@Service
public class PageService {

    private final PageRepository repo;

    public PageService(PageRepository repo) {
        this.repo = repo;
    }

    public Page getBySlug(String slug) {
        return repo.findBySlug(slug)
                .orElseThrow(() -> new RuntimeException("Page not found"));
    }

    public Page updatePage(String slug, Page updated) {
        Page existing = getBySlug(slug);
        existing.setTitle(updated.getTitle());
        existing.setBody(updated.getBody());
        return repo.save(existing);
    }
}
