package org.gilroycoalition.community_site.update.services;

import org.gilroycoalition.community_site.update.models.Update;
import org.gilroycoalition.community_site.update.repositories.UpdateRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UpdateService {

    private final UpdateRepository repo;

    public UpdateService(UpdateRepository repo) {
        this.repo = repo;
    }

    public List<Update> getFeed() {
        return repo.findAllByOrderByPinnedDescCreatedAtDesc();
    }

    public Update create(Update update) {
        return repo.save(update);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
