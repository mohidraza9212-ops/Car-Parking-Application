package com.parking.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AuthActivity extends AppCompatActivity {

    LinearLayout layoutLogin, layoutRegister, layoutForgot, layoutReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_auth);

        layoutLogin    = findViewById(R.id.layoutLogin);
        layoutRegister = findViewById(R.id.layoutRegister);
        layoutForgot   = findViewById(R.id.layoutForgot);
        layoutReset    = findViewById(R.id.layoutReset);

        // ---------- LOGIN ----------
        EditText etEmail = findViewById(R.id.etLoginEmail);
        EditText etPass  = findViewById(R.id.etLoginPass);
        CheckBox cb      = findViewById(R.id.cbRemember);

        findViewById(R.id.btnLogin).setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String pass  = etPass.getText().toString().trim();

            if (email.isEmpty()) { etEmail.setError("Enter email"); return; }
            if (pass.length() < 6) { etPass.setError("Min 6 characters"); return; }

            Intent i = new Intent(AuthActivity.this, LandingActivity.class);
            i.putExtra("user_email", email);
            startActivity(i);
            finish();
        });

        cb.setOnCheckedChangeListener((btn, checked) ->
                Toast.makeText(this, checked ? "Will remember" : "Won't remember",
                        Toast.LENGTH_SHORT).show());

        findViewById(R.id.tvGoRegister).setOnClickListener(v -> show(layoutRegister));
        findViewById(R.id.tvForgot).setOnClickListener(v -> show(layoutForgot));

        // ---------- REGISTER ----------
        EditText etName    = findViewById(R.id.etName);
        EditText etRegMail = findViewById(R.id.etRegEmail);
        EditText etRegPass = findViewById(R.id.etRegPass);
        EditText etConfirm = findViewById(R.id.etConfirmPass);
        RadioGroup rg      = findViewById(R.id.rgVehicle);
        Spinner spCity     = findViewById(R.id.spCity);

        String[] cities = {"Rawalpindi", "Islamabad", "Lahore", "Karachi", "Abbottabad"};
        spCity.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, cities));

        findViewById(R.id.btnRegister).setOnClickListener(v -> {
            if (etName.getText().toString().trim().isEmpty()) {
                etName.setError("Enter name"); return;
            }
            if (etRegMail.getText().toString().trim().isEmpty()) {
                etRegMail.setError("Enter email"); return;
            }
            String p1 = etRegPass.getText().toString();
            String p2 = etConfirm.getText().toString();
            if (p1.length() < 6) { etRegPass.setError("Min 6 characters"); return; }
            if (!p1.equals(p2))  { etConfirm.setError("Passwords do not match"); return; }

            String vehicle = (rg.getCheckedRadioButtonId() == R.id.rbCar) ? "Car" : "Bike";
            String city = spCity.getSelectedItem().toString();

            Toast.makeText(this, "Registered: " + vehicle + ", " + city,
                    Toast.LENGTH_LONG).show();
            show(layoutLogin);
        });

        findViewById(R.id.tvBackLogin1).setOnClickListener(v -> show(layoutLogin));

        // ---------- FORGOT ----------
        EditText etForgot = findViewById(R.id.etForgotEmail);
        findViewById(R.id.btnSendCode).setOnClickListener(v -> {
            if (etForgot.getText().toString().trim().isEmpty()) {
                etForgot.setError("Enter email"); return;
            }
            Toast.makeText(this, "Code sent to your email", Toast.LENGTH_SHORT).show();
            show(layoutReset);
        });
        findViewById(R.id.tvBackLogin2).setOnClickListener(v -> show(layoutLogin));

        // ---------- RESET ----------
        EditText etNew  = findViewById(R.id.etNewPass);
        EditText etNew2 = findViewById(R.id.etConfirmNewPass);
        findViewById(R.id.btnReset).setOnClickListener(v -> {
            String a = etNew.getText().toString();
            String b = etNew2.getText().toString();
            if (a.length() < 6) { etNew.setError("Min 6 characters"); return; }
            if (!a.equals(b))   { etNew2.setError("Passwords do not match"); return; }
            Toast.makeText(this, "Password reset successful", Toast.LENGTH_SHORT).show();
            show(layoutLogin);
        });
    }

    // Ek section dikhao, baaqi teen chhupa do
    private void show(LinearLayout target) {
        layoutLogin.setVisibility(View.GONE);
        layoutRegister.setVisibility(View.GONE);
        layoutForgot.setVisibility(View.GONE);
        layoutReset.setVisibility(View.GONE);
        target.setVisibility(View.VISIBLE);
    }
}