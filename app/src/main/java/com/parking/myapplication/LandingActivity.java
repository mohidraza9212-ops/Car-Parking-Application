package com.parking.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class LandingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_landing);

        // Auth screen se bheja hua email lo
        String email = getIntent().getStringExtra("user_email");
        ((TextView) findViewById(R.id.tvWelcome)).setText("Welcome, " + email);

        // Har card ka click event
        findViewById(R.id.cardBook).setOnClickListener(v -> open(BookSlotActivity.class));
        findViewById(R.id.cardBookings).setOnClickListener(v -> open(MyBookingsActivity.class));
        findViewById(R.id.cardVehicles).setOnClickListener(v -> open(VehiclesActivity.class));
        findViewById(R.id.cardPayments).setOnClickListener(v -> open(PaymentsActivity.class));
        findViewById(R.id.cardProfile).setOnClickListener(v -> open(ProfileActivity.class));
        findViewById(R.id.cardSettings).setOnClickListener(v -> open(SettingsActivity.class));
    }

    // Intent se doosri screen kholo
    private void open(Class<?> target) {
        startActivity(new Intent(this, target));
    }
}