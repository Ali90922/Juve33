// ================================
// File: main/java/com/fanfit/persistence/FollowRepositoryStub.java
// (Not in your list, but needed to actually run the feature.)
// ================================
package com.fanfit.persistence;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class FollowRepositoryStub implements FollowRepository {

    // userEmail -> set(teamId)
    private final Map<String, HashSet<String>> follows = new HashMap<>();

    @Override
    public List<String> getFollowedTeamIds(String userEmail) {
        String email = normalize(userEmail);
        HashSet<String> set = follows.get(email);
        if (set == null) return new ArrayList<>();
        return new ArrayList<>(set);
    }

    @Override
    public boolean isFollowed(String userEmail, String teamId) {
        String email = normalize(userEmail);
        HashSet<String> set = follows.get(email);
        return set != null && set.contains(teamId);
    }

    @Override
    public void follow(String userEmail, String teamId) {
        String email = normalize(userEmail);
        follows.putIfAbsent(email, new HashSet<>());
        follows.get(email).add(teamId);
    }

    @Override
    public void unfollow(String userEmail, String teamId) {
        String email = normalize(userEmail);
        HashSet<String> set = follows.get(email);
        if (set != null) set.remove(teamId);
    }

    @Override
    public void clearAll(String userEmail) {
        follows.remove(normalize(userEmail));
    }

    private String normalize(String email) {
        if (email == null) return "";
        return email.trim().toLowerCase();
    }
}
