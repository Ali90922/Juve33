package com.fanfit.presentation;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import com.fanfit.R;
import com.fanfit.application.AppServices;
import com.fanfit.business.Team;
import com.fanfit.business.TeamService;

import java.util.ArrayList;
import java.util.List;

public class FollowedTeamsActivity extends AppCompatActivity {

    public static final String EXTRA_EMAIL = "EXTRA_EMAIL";

    private TeamService teamService;
    private String userEmail;

    private final List<Team> followedTeams = new ArrayList<>();
    private final List<String> rows = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_followed_teams);

        // Action bar back arrow
        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setTitle("My Teams");
            actionBar.setDisplayHomeAsUpEnabled(true);
        }

        userEmail = getIntent().getStringExtra(EXTRA_EMAIL);
        teamService = AppServices.teamService();

        ListView listView = findViewById(R.id.followedListView);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, rows);
        listView.setAdapter(adapter);

        // Tap to unfollow
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Team team = followedTeams.get(position);
            teamService.unfollowTeam(userEmail, team.getId());
            Toast.makeText(this, "Unfollowed: " + team.getName(), Toast.LENGTH_SHORT).show();
            refreshList();
        });

        refreshList();
    }

    private void refreshList() {
        followedTeams.clear();
        rows.clear();

        List<Team> teams = teamService.getFollowedTeams(userEmail);
        followedTeams.addAll(teams);

        for (Team t : teams) {
            rows.add(t.toString() + "  (tap to unfollow)");
        }

        adapter.notifyDataSetChanged();

        if (teams.isEmpty()) {
            Toast.makeText(this, "No followed teams yet.", Toast.LENGTH_SHORT).show();
        }
    }

    // Back arrow behavior
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
