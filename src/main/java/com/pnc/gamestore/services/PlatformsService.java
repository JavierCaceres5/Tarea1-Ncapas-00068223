package com.pnc.gamestore.services;

import com.pnc.gamestore.exception.BusinessRuleException;
import com.pnc.gamestore.model.Platforms;
import com.pnc.gamestore.repositories.PlatformsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PlatformsService {

    @Autowired
    private PlatformsRepository platformsRepository;

    public List<Platforms> getAll() {
        return platformsRepository.findAll();
    }

    public Platforms getById(UUID id) {
        return platformsRepository.findById(id).orElse(null);
    }

    public Platforms create(Platforms platform) {
        if (platform.getName() == null || platform.getName().isBlank()) {
            throw new BusinessRuleException("Platform name is required");
        }
        if (platform.getCompany() == null || platform.getCompany().isBlank()) {
            throw new BusinessRuleException("Platform company is required");
        }
        if (platformsRepository.findByName(platform.getName()).isPresent()) {
            throw new BusinessRuleException("Platform name already exists");
        }
        return platformsRepository.save(platform);
    }

    public Platforms update(UUID id, Platforms updated) {
        Platforms existing = platformsRepository.findById(id)
                .orElseThrow(BusinessRuleException::new);

        if (updated.getName() == null || updated.getName().isBlank()) {
            throw new BusinessRuleException("Platform name is required");
        }
        if (updated.getCompany() == null || updated.getCompany().isBlank()) {
            throw new BusinessRuleException("Platform company is required");
        }

        platformsRepository.findByName(updated.getName()).ifPresent(found -> {
            if (!found.getId().equals(id)) throw new BusinessRuleException("Platform name already exists");
        });

        existing.setName(updated.getName());
        existing.setCompany(updated.getCompany());
        return platformsRepository.save(existing);
    }

    public void delete(UUID id) {
        if (!platformsRepository.existsById(id)) throw new BusinessRuleException();
        platformsRepository.deleteById(id);
    }
}
