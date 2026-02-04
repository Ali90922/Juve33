package com.fanfit.business;

import com.fanfit.persistence.UserRepository;

public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public void register(UserProfile profile) {
        repo.save(profile);
    }

    public UserProfile find(String email) {
        return repo.getByEmail(email);
    }
}
