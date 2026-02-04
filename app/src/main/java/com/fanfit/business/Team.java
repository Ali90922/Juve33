// ================================
// File: main/java/com/fanfit/business/Team.java
// ================================
package com.fanfit.business;

import java.util.Objects;

public final class Team {
    private final String id;     // stable string id (ex: "nhl-wpg")
    private final String name;   // "Winnipeg Jets"
    private final League league; // NHL, NBA, etc.

    public Team(String id, String name, League league) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("id required");
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("name required");
        if (league == null) throw new IllegalArgumentException("league required");
        this.id = id.trim();
        this.name = name.trim();
        this.league = league;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public League getLeague() { return league; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Team)) return false;
        Team team = (Team) o;
        return id.equals(team.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return name + " (" + league.displayName() + ")";
    }
}
