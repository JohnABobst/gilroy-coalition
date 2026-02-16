package org.gilroycoalition.community_site.update.controllers;

import org.gilroycoalition.community_site.update.models.Update;
import org.gilroycoalition.community_site.update.services.UpdateService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/updates")
@CrossOrigin
public class UpdateController {

    private final UpdateService service;

    public UpdateController(UpdateService service) {
        this.service = service;
    }

    @GetMapping
    public List<Update> getFeed() {
        return service.getFeed();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Update create(@RequestBody Update update) {
        return service.create(update);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
