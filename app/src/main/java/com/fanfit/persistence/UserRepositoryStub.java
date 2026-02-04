package com.fanfit.persistence;

import com.fanfit.business.UserProfile;
import java.util.HashMap;
import java.util.Map;

public class UserRepositoryStub implements UserRepository {

    private final Map<String, UserProfile> users = new HashMap<>();

    public UserRepositoryStub() {
        // predefined seed data (also required by spec idea)
        users.put("demo@fanfit.com",
                new UserProfile(
                        "Demo User",
                        "demo@fanfit.com",
                        "Auto",
                        true,
                        false,
                        "12-hour",
                        "System"
                ));
    }

    @Override
    public void save(UserProfile profile) {
        users.put(profile.email, profile);
    }

    @Override
    public UserProfile getByEmail(String email) {
        return users.get(email);
    }
}
