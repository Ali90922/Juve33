package com.fanfit.persistence;

import com.fanfit.business.UserProfile;

public interface UserRepository {
    void save(UserProfile profile);
    UserProfile getByEmail(String email);
}
