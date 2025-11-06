package com.tnsif.PlacementManagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.PlacementManagement.entity.Admin;
import com.tnsif.PlacementManagement.repository.AdminRepository;

@Service
public class AdminService {

    @Autowired
    private AdminRepository repo;

    public List<Admin> listAll() {
        return repo.findAll();
    }

    public void save(Admin admin) {
        repo.save(admin);
    }

    public Admin get(Integer id) {
        return repo.findById(id).orElseThrow();
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }

    public void update(Admin admin) {
        repo.save(admin);
    }
}
