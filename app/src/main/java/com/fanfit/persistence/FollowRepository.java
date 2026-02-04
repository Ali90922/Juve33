// ================================
// File: main/java/com/fanfit/persistence/FollowRepository.java
// ================================
package com.fanfit.persistence;

import java.util.List;

public interface FollowRepository {
    List<String> getFollowedTeamIds(String userEmail);
    boolean isFollowed(String userEmail, String teamId);
    void follow(String userEmail, String teamId);
    void unfollow(String userEmail, String teamId);
    void clearAll(String userEmail);
}
