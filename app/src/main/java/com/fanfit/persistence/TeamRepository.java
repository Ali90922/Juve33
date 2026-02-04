package com.fanfit.persistence;

import com.fanfit.business.League;
import com.fanfit.business.Team;

import java.util.List;

public interface TeamRepository {
    List<Team> getAll();
    List<Team> search(String query);
    Team getById(String teamId);
    List<Team> getByIds(List<String> teamIds);

    // NEW
    List<Team> getByLeague(League league);
}
