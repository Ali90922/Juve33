// ================================
// File: main/java/com/fanfit/persistence/TeamRepositoryStub.java
// ================================
package com.fanfit.persistence;

import com.fanfit.business.League;
import com.fanfit.business.Team;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TeamRepositoryStub implements TeamRepository {

    private final List<Team> teams;

    public TeamRepositoryStub() {
        List<Team> seed = new ArrayList<>();

        // NHL
        seed.add(new Team("nhl-wpg", "Winnipeg Jets", League.NHL));
        seed.add(new Team("nhl-chi", "Chicago Blackhawks", League.NHL));
        seed.add(new Team("nhl-tor", "Toronto Maple Leafs", League.NHL));
        seed.add(new Team("nhl-mtl", "Montreal Canadiens", League.NHL));

        // NBA
        seed.add(new Team("nba-lal", "Los Angeles Lakers", League.NBA));
        seed.add(new Team("nba-bos", "Boston Celtics", League.NBA));

        // EPL
        seed.add(new Team("epl-ars", "Arsenal", League.EPL));
        seed.add(new Team("epl-liv", "Liverpool", League.EPL));

        // Serie A
        seed.add(new Team("sa-juv", "Juventus", League.SERIE_A));
        seed.add(new Team("sa-int", "Inter", League.SERIE_A));

        this.teams = Collections.unmodifiableList(seed);
    }

    @Override
    public List<Team> getAll() {
        return new ArrayList<>(teams);
    }

    @Override
    public List<Team> search(String query) {
        String q = (query == null) ? "" : query.trim().toLowerCase();
        if (q.isEmpty()) return getAll();

        List<Team> out = new ArrayList<>();
        for (Team t : teams) {
            String name = t.getName().toLowerCase();
            String league = t.getLeague().displayName().toLowerCase();
            if (name.contains(q) || league.contains(q)) {
                out.add(t);
            }
        }
        return out;
    }

    @Override
    public Team getById(String teamId) {
        if (teamId == null) return null;
        for (Team t : teams) {
            if (t.getId().equals(teamId)) return t;
        }
        return null;
    }

    @Override
    public List<Team> getByIds(List<String> teamIds) {
        List<Team> out = new ArrayList<>();
        if (teamIds == null) return out;

        for (String id : teamIds) {
            Team t = getById(id);
            if (t != null) out.add(t);
        }
        return out;
    }


    @Override
    public List<Team> getByLeague(League league) {
        List<Team> out = new ArrayList<>();
        if (league == null) return out;

        for (Team t : teams) {
            if (t.getLeague() == league) out.add(t);
        }
        return out;
    }

}
