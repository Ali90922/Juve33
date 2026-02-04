package com.fanfit.application;

import com.fanfit.business.TeamService;
import com.fanfit.business.UserService;
import com.fanfit.persistence.FollowRepository;
import com.fanfit.persistence.FollowRepositoryStub;
import com.fanfit.persistence.TeamRepository;
import com.fanfit.persistence.TeamRepositoryStub;
import com.fanfit.persistence.UserRepositoryStub;

/**
 * AppServices
 *
 * Central service locator for the application.
 * Responsible for constructing and providing shared service instances.
 *
 * This keeps UI code decoupled from persistence and supports layered architecture.
 */
public final class AppServices {

    private static UserService userService;
    private static TeamService teamService;

    // repositories (stub implementations for Iteration 1)
    private static TeamRepository teamRepository;
    private static FollowRepository followRepository;

    private AppServices() {
        // prevent instantiation
    }

    /**
     * Provides the UserService (persistent user profile feature).
     */
    public static UserService userService() {
        if (userService == null) {
            userService = new UserService(new UserRepositoryStub());
        }
        return userService;
    }

    /**
     * Provides the TeamService (team selection & following feature).
     */
    public static TeamService teamService() {
        if (teamService == null) {
            teamRepository = new TeamRepositoryStub();
            followRepository = new FollowRepositoryStub();
            teamService = new TeamService(teamRepository, followRepository);
        }
        return teamService;
    }
}
