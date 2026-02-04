// ================================
// File: main/java/com/fanfit/business/TeamService.java
// ================================
package com.fanfit.business;

import com.fanfit.persistence.FollowRepository;
import com.fanfit.persistence.TeamRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TeamService {

    private final TeamRepository teamRepo;
    private final FollowRepository followRepo;

    public TeamService(TeamRepository teamRepo, FollowRepository followRepo) {
        if (teamRepo == null) throw new IllegalArgumentException("teamRepo required");
        if (followRepo == null) throw new IllegalArgumentException("followRepo required");
        this.teamRepo = teamRepo;
        this.followRepo = followRepo;
    }

    public List<Team> searchTeams(String query) {
        List<Team> results = teamRepo.search(query);
        // Nice UX: stable sorting by league then name
        results.sort(Comparator
                .comparing((Team t) -> t.getLeague().displayName())
                .thenComparing(Team::getName));
        return results;
    }

    public void followTeam(String userEmail, String teamId) {
        requireUser(userEmail);
        requireTeam(teamId);
        if (teamRepo.getById(teamId) == null) {
            throw new IllegalArgumentException("Unknown teamId: " + teamId);
        }
        followRepo.follow(userEmail, teamId);
    }

    public void unfollowTeam(String userEmail, String teamId) {
        requireUser(userEmail);
        requireTeam(teamId);
        followRepo.unfollow(userEmail, teamId);
    }

    public boolean isFollowed(String userEmail, String teamId) {
        requireUser(userEmail);
        requireTeam(teamId);
        return followRepo.isFollowed(userEmail, teamId);
    }

    public List<Team> getFollowedTeams(String userEmail) {
        requireUser(userEmail);
        List<String> ids = followRepo.getFollowedTeamIds(userEmail);
        if (ids.isEmpty()) return new ArrayList<>();

        List<Team> teams = teamRepo.getByIds(ids);
        teams.sort(Comparator
                .comparing((Team t) -> t.getLeague().displayName())
                .thenComparing(Team::getName));
        return teams;
    }

    private void requireUser(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("userEmail required");
        }
    }

    private void requireTeam(String teamId) {
        if (teamId == null || teamId.trim().isEmpty()) {
            throw new IllegalArgumentException("teamId required");
        }
    }

    public List<Team> getTeamsByLeague(League league) {
        List<Team> results = teamRepo.getByLeague(league);
        results.sort(Comparator.comparing(Team::getName));
        return results;
    }

}
