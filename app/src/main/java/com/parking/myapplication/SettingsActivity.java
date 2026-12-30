package com.parking.myapplication;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_module);

        ((TextView) findViewById(R.id.tvTitle)).setText(R.string.settings);
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }
}