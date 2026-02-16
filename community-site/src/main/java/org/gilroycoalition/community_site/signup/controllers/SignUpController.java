package org.gilroycoalition.community_site.signup.controllers;

import org.gilroycoalition.community_site.signup.models.SignUp;
import org.gilroycoalition.community_site.signup.services.SignUpService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/signup")
@CrossOrigin
public class SignUpController {

    private final SignUpService service;

    public SignUpController(SignUpService service) {
        this.service = service;
    }

    // Public endpoint
    @PostMapping
    public SignUp create(@RequestBody SignUp signup) {
        return service.create(signup);
    }

    // Admin-only endpoint
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<SignUp> getAll() {
        return service.findAll();
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
