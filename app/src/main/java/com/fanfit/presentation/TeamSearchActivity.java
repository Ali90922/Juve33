package com.fanfit.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.fanfit.R;
import com.fanfit.application.AppServices;
import com.fanfit.business.League;
import com.fanfit.business.Team;
import com.fanfit.business.TeamService;

import java.util.ArrayList;
import java.util.List;

public class TeamSearchActivity extends AppCompatActivity {

    public static final String EXTRA_EMAIL = "EXTRA_EMAIL";

    // ✅ These were missing (this is why you got "Cannot resolve symbol leagueSpinner" etc.)
    private Spinner leagueSpinner;
    private EditText searchInput;
    private ListView teamListView;
    private Button viewFollowedBtn;

    private TeamService teamService;
    private String userEmail;

    private ArrayAdapter<String> listAdapter;
    private final List<Team> currentTeams = new ArrayList<>();
    private final List<String> currentRows = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_team_search);

        teamService = AppServices.teamService();
        userEmail = getIntent().getStringExtra(EXTRA_EMAIL);

        leagueSpinner = findViewById(R.id.leagueSpinner);
        searchInput = findViewById(R.id.searchInput);
        teamListView = findViewById(R.id.teamListView);
        viewFollowedBtn = findViewById(R.id.viewFollowedBtn);

        // Spinner adapter (shows leagues)
        ArrayAdapter<League> leagueAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                League.values()
        );
        leagueAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        leagueSpinner.setAdapter(leagueAdapter);

        // List adapter
        listAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, currentRows);
        teamListView.setAdapter(listAdapter);

        // Refresh when league changes
        leagueSpinner.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
                refreshList();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) { }
        });

        // Optional: filter by name inside selected league
        searchInput.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { refreshList(); }
            @Override public void afterTextChanged(Editable s) {}
        });

        // Tap team to follow/unfollow
        teamListView.setOnItemClickListener((parent, view, position, id) -> {
            Team team = currentTeams.get(position);

            boolean followed = teamService.isFollowed(userEmail, team.getId());
            if (followed) {
                teamService.unfollowTeam(userEmail, team.getId());
                Toast.makeText(this, "Unfollowed: " + team.getName(), Toast.LENGTH_SHORT).show();
            } else {
                teamService.followTeam(userEmail, team.getId());
                Toast.makeText(this, "Followed: " + team.getName(), Toast.LENGTH_SHORT).show();
            }

            refreshList();
        });

        viewFollowedBtn.setOnClickListener(v -> {
            Intent i = new Intent(this, FollowedTeamsActivity.class);
            i.putExtra(FollowedTeamsActivity.EXTRA_EMAIL, userEmail);
            startActivity(i);
        });

        refreshList();
    }

    private void refreshList() {
        League selectedLeague = (League) leagueSpinner.getSelectedItem();
        String q = searchInput.getText().toString().trim().toLowerCase();

        List<Team> base = teamService.getTeamsByLeague(selectedLeague);

        currentTeams.clear();
        currentRows.clear();

        for (Team t : base) {
            if (!q.isEmpty() && !t.getName().toLowerCase().contains(q)) continue;

            currentTeams.add(t);
            boolean followed = teamService.isFollowed(userEmail, t.getId());
            currentRows.add((followed ? "✓ " : "  ") + t.toString());
        }

        listAdapter.notifyDataSetChanged();
    }
}
