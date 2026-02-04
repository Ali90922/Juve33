package com.fanfit.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.fanfit.R;
import com.fanfit.application.AppServices;
import com.fanfit.business.UserProfile;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText user = findViewById(R.id.usernameInput);
        EditText pass = findViewById(R.id.passwordInput); // unused for now (Iteration 1)
        Button login = findViewById(R.id.loginButton);
        Button signup = findViewById(R.id.signupButton);

        // LOGIN
        login.setOnClickListener(v -> {
            String email = user.getText().toString().trim();

            if (email.isEmpty()) {
                Toast.makeText(this, "Enter email", Toast.LENGTH_SHORT).show();
                return;
            }

            UserProfile profile = AppServices.userService().find(email);

            if (profile == null) {
                Toast.makeText(this, "No such account", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(
                        this,
                        "Welcome " + profile.fullName,
                        Toast.LENGTH_SHORT
                ).show();

                // 🚀 GO TO TEAM SEARCH AFTER LOGIN
                Intent intent = new Intent(MainActivity.this, TeamSearchActivity.class);
                intent.putExtra(TeamSearchActivity.EXTRA_EMAIL, email);
                startActivity(intent);
            }
        });

        // SIGNUP
        signup.setOnClickListener(v -> {
            Intent i = new Intent(this, SignupActivity.class);
            startActivity(i);
        });
    }
}
