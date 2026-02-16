package org.gilroycoalition.community_site.page.controllers;

import org.gilroycoalition.community_site.page.models.Page;
import org.gilroycoalition.community_site.page.services.PageService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/pages")
@CrossOrigin
public class PageController {

    private final PageService service;

    public PageController(PageService service) {
        this.service = service;
    }

    @GetMapping("/{slug}")
    public Page getPage(@PathVariable String slug) {
        return service.getBySlug(slug);
    }

    @PutMapping("/{slug}")
    public Page updatePage(
            @PathVariable String slug,
            @RequestBody Page page
    ) {
        return service.updatePage(slug, page);
    }
}
