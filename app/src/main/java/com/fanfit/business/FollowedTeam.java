// ================================
// File: main/java/com/fanfit/business/FollowedTeam.java
// ================================
package com.fanfit.business;

import java.util.Objects;

public final class FollowedTeam {
    private final String userEmail;
    private final String teamId;

    public FollowedTeam(String userEmail, String teamId) {
        if (userEmail == null || userEmail.trim().isEmpty()) throw new IllegalArgumentException("userEmail required");
        if (teamId == null || teamId.trim().isEmpty()) throw new IllegalArgumentException("teamId required");
        this.userEmail = userEmail.trim().toLowerCase();
        this.teamId = teamId.trim();
    }

    public String getUserEmail() { return userEmail; }
    public String getTeamId() { return teamId; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FollowedTeam)) return false;
        FollowedTeam that = (FollowedTeam) o;
        return userEmail.equals(that.userEmail) && teamId.equals(that.teamId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userEmail, teamId);
    }
}
