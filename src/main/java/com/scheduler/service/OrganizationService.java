package com.scheduler.service;

import com.scheduler.entity.Organization;
import com.scheduler.repository.OrganizationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrganizationService {

    private final OrganizationRepository repository;

    public OrganizationService(OrganizationRepository repository) {
        this.repository = repository;
    }

    public Organization save(Organization organization) {
        return repository.save(organization);
    }

    public List<Organization> getAll() {
        return repository.findAll();
    }

    public Organization getById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}