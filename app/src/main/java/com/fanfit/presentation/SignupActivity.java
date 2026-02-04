package com.fanfit.presentation;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.fanfit.R;
import com.fanfit.application.AppServices;
import com.fanfit.business.UserProfile;

public class SignupActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        EditText fullName = findViewById(R.id.fullNameInput);
        EditText email = findViewById(R.id.emailInput);
        EditText pass1 = findViewById(R.id.passwordInput);
        EditText pass2 = findViewById(R.id.confirmPasswordInput);

        Spinner timezoneSpinner = findViewById(R.id.timezoneSpinner);

        Switch notifSwitch = findViewById(R.id.notificationsSwitch);
        Switch wifiOnlySwitch = findViewById(R.id.wifiOnlySwitch);

        RadioGroup timeFormatGroup = findViewById(R.id.timeFormatGroup);

        Spinner themeSpinner = findViewById(R.id.themeSpinner);

        Button createBtn = findViewById(R.id.createAccountButton);

        ArrayAdapter<String> tzAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Auto (device)", "America/Winnipeg", "America/Toronto", "America/Vancouver", "UTC"}
        );
        timezoneSpinner.setAdapter(tzAdapter);

        ArrayAdapter<String> themeAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"System", "Light", "Dark"}
        );
        themeSpinner.setAdapter(themeAdapter);

        createBtn.setOnClickListener(v -> {
            String name = fullName.getText().toString().trim();
            String em = email.getText().toString().trim();
            String p1 = pass1.getText().toString();
            String p2 = pass2.getText().toString();

            if (name.isEmpty() || em.isEmpty() || p1.isEmpty() || p2.isEmpty()) {
                Toast.makeText(this, "Please fill in all required fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!em.contains("@")) {
                Toast.makeText(this, "Enter a valid email", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!p1.equals(p2)) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            String tz = timezoneSpinner.getSelectedItem().toString();
            boolean notifications = notifSwitch.isChecked();
            boolean wifiOnly = wifiOnlySwitch.isChecked();

            int selectedTimeFormatId = timeFormatGroup.getCheckedRadioButtonId();
            String timeFormat = (selectedTimeFormatId == R.id.format24) ? "24-hour" : "12-hour";

            String theme = themeSpinner.getSelectedItem().toString();

            // ✅ Save to stub DB via business layer (Iteration 1 style)
            UserProfile profile = new UserProfile(
                    name,
                    em,
                    tz,
                    notifications,
                    wifiOnly,
                    timeFormat,
                    theme
            );

            AppServices.userService().register(profile);

            Toast.makeText(this, "Account created (saved)", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
