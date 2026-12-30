package com.parking.myapplication;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class BookSlotActivity extends AppCompatActivity {

    private Spinner spLocation, spFloor, spDuration, spPayment;
    private RadioGroup rgVehicleType;
    private CheckBox cbValet, cbWash, cbEvCharging;
    private TextView tvTotalPrice, tvSelectedSlotInfo;

    private Button selectedSlotButton = null;
    private String selectedSlotName = "";

    private final Button[] slotButtons = new Button[8];
    private final boolean[] slotBooked = {false, true, false, false, true, false, false, false}; // A-02 and A-05 booked

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_book_slot);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        spLocation = findViewById(R.id.spLocation);
        spFloor = findViewById(R.id.spFloor);
        spDuration = findViewById(R.id.spDuration);
        spPayment = findViewById(R.id.spPayment);
        rgVehicleType = findViewById(R.id.rgVehicleType);
        cbValet = findViewById(R.id.cbValet);
        cbWash = findViewById(R.id.cbWash);
        cbEvCharging = findViewById(R.id.cbEvCharging);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);
        tvSelectedSlotInfo = findViewById(R.id.tvSelectedSlotInfo);
        Button btnConfirmBooking = findViewById(R.id.btnConfirmBooking);

        // 1. Locations
        String[] locations = {
                "Giga Mall Parking (Sector A)",
                "Centaurus Mall (Underground)",
                "Commercial Market Zone A",
                "Airport Terminal 1 Plaza",
                "City Center Multi-Story Plaza"
        };
        spLocation.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, locations));

        // 2. Floors
        String[] floors = {
                "Ground Floor (VIP)",
                "Basement 1 (Standard)",
                "Basement 2 (Economy)",
                "Rooftop (Open Parking)"
        };
        spFloor.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, floors));

        // 3. Durations
        String[] durations = {
                "1 Hour (Rs. 50)",
                "2 Hours (Rs. 100)",
                "4 Hours (Rs. 180)",
                "Full Day (Rs. 350)"
        };
        spDuration.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, durations));

        // 4. Payment Methods
        String[] payments = {
                "Cash on Arrival",
                "Credit / Debit Card",
                "EasyPaisa / JazzCash",
                "Google Pay / Digital Wallet"
        };
        spPayment.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, payments));

        // Slot buttons setup
        slotButtons[0] = findViewById(R.id.btnSlotA1);
        slotButtons[1] = findViewById(R.id.btnSlotA2);
        slotButtons[2] = findViewById(R.id.btnSlotA3);
        slotButtons[3] = findViewById(R.id.btnSlotA4);
        slotButtons[4] = findViewById(R.id.btnSlotA5);
        slotButtons[5] = findViewById(R.id.btnSlotA6);
        slotButtons[6] = findViewById(R.id.btnSlotA7);
        slotButtons[7] = findViewById(R.id.btnSlotA8);

        setupSlots();

        // Listeners for price calculation
        spDuration.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) { calculatePrice(); }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        cbValet.setOnCheckedChangeListener((v, c) -> calculatePrice());
        cbWash.setOnCheckedChangeListener((v, c) -> calculatePrice());
        cbEvCharging.setOnCheckedChangeListener((v, c) -> calculatePrice());

        calculatePrice();

        btnConfirmBooking.setOnClickListener(v -> confirmBooking());
    }

    private void setupSlots() {
        for (int i = 0; i < slotButtons.length; i++) {
            final int index = i;
            final Button btn = slotButtons[i];

            if (slotBooked[i]) {
                btn.setBackgroundColor(Color.parseColor("#E53935")); // Red
                btn.setText(btn.getText() + " (Booked)");
                btn.setEnabled(false);
            } else {
                btn.setBackgroundColor(Color.parseColor("#2E7D32")); // Green
                btn.setOnClickListener(v -> selectSlot(btn, index));
            }
        }
    }

    private void selectSlot(Button btn, int index) {
        if (selectedSlotButton != null && selectedSlotButton != btn) {
            // Reset previous selection color
            selectedSlotButton.setBackgroundColor(Color.parseColor("#2E7D32"));
        }

        selectedSlotButton = btn;
        selectedSlotName = "A-0" + (index + 1);
        btn.setBackgroundColor(Color.parseColor("#1565C0")); // Blue for selected
        tvSelectedSlotInfo.setText("Selected Slot: " + selectedSlotName);
        Toast.makeText(this, "Selected Slot: " + selectedSlotName, Toast.LENGTH_SHORT).show();
    }

    private int calculatePrice() {
        int basePrice = 50;
        int durationPos = spDuration.getSelectedItemPosition();
        switch (durationPos) {
            case 0: basePrice = 50; break;
            case 1: basePrice = 100; break;
            case 2: basePrice = 180; break;
            case 3: basePrice = 350; break;
        }

        if (cbValet.isChecked()) basePrice += 100;
        if (cbWash.isChecked()) basePrice += 200;
        if (cbEvCharging.isChecked()) basePrice += 150;

        tvTotalPrice.setText("Total Price: Rs. " + basePrice);
        return basePrice;
    }

    private void confirmBooking() {
        if (selectedSlotButton == null) {
            Toast.makeText(this, "Please select an available slot first!", Toast.LENGTH_SHORT).show();
            return;
        }

        String location = spLocation.getSelectedItem().toString();
        String floor = spFloor.getSelectedItem().toString();
        String duration = spDuration.getSelectedItem().toString();
        String payment = spPayment.getSelectedItem().toString();
        int total = calculatePrice();

        int vehicleId = rgVehicleType.getCheckedRadioButtonId();
        String vehicleType = "Car";
        if (vehicleId == R.id.rbBikeType) vehicleType = "Bike";
        else if (vehicleId == R.id.rbSuvType) vehicleType = "SUV";
        else if (vehicleId == R.id.rbEvType) vehicleType = "EV";

        StringBuilder services = new StringBuilder();
        if (cbValet.isChecked()) services.append("\n• Valet Parking");
        if (cbWash.isChecked()) services.append("\n• Car Wash");
        if (cbEvCharging.isChecked()) services.append("\n• EV Charging");
        if (services.length() == 0) services.append("\n• None");

        String message = "Location: " + location + "\n" +
                "Floor: " + floor + "\n" +
                "Slot: " + selectedSlotName + "\n" +
                "Vehicle: " + vehicleType + "\n" +
                "Duration: " + duration + "\n" +
                "Payment: " + payment + "\n" +
                "Services:" + services + "\n\n" +
                "Total Amount: Rs. " + total;

        new AlertDialog.Builder(this)
                .setTitle("Confirm Booking")
                .setMessage(message)
                .setPositiveButton("Confirm & Pay", (dialog, which) -> {
                    Toast.makeText(BookSlotActivity.this, "Booking Successful for Slot " + selectedSlotName + "!", Toast.LENGTH_LONG).show();
                    finish();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}