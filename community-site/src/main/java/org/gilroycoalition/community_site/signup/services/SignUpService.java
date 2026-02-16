package org.gilroycoalition.community_site.signup.services;

import org.gilroycoalition.community_site.signup.models.SignUp;
import org.gilroycoalition.community_site.signup.repositories.SignUpRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SignUpService {

    private final SignUpRepository repo;

    public SignUpService(SignUpRepository repo) {
        this.repo = repo;
    }

    public SignUp create(SignUp SignUp) {
        return repo.save(SignUp);
    }

    public List<SignUp> findAll() {
        return repo.findAll();
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
