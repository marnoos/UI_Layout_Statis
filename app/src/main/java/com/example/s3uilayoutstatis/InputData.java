package com.example.s3uilayoutstatis;

import android.os.Bundle;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class InputData extends AppCompatActivity {
    EditText etNama, etNim, etEmail;
    RadioGroup rgGender;
    Spinner spProdi;
    CheckBox cbAI, cbCyber, cbWeb;
    Switch switchStatus;
    Button btnSubmit, btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_input_data);

        etNama = findViewById(R.id.etNama);
        etNim = findViewById(R.id.etNim);
        etEmail = findViewById(R.id.etEmail);
        rgGender = findViewById(R.id.rgGender);
        spProdi = findViewById(R.id.spProdi);
        cbAI = findViewById(R.id.cbAI);
        cbCyber = findViewById(R.id.cbCyber);
        cbWeb = findViewById(R.id.cbWeb);
        switchStatus = findViewById(R.id.switchStatus);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnReset = findViewById(R.id.btnReset);

        // Data Spinner
        String[] prodi = {"Teknologi Informasi", "Sistem Informasi", "Informatika"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, prodi);
        spProdi.setAdapter(adapter);

        btnSubmit.setOnClickListener(v -> {
            Toast.makeText(this, "Data berhasil disubmit", Toast.LENGTH_SHORT).show();
        });

        btnReset.setOnClickListener(v -> {
            etNama.setText("");
            etNim.setText("");
            etEmail.setText("");
            rgGender.clearCheck();
            cbAI.setChecked(false);
            cbCyber.setChecked(false);
            cbWeb.setChecked(false);
            switchStatus.setChecked(false);
        });

    }
}