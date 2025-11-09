package com.example.calculatriceapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class LongueurActivity extends AppCompatActivity {

    private EditText etInput;
    private Spinner spinnerFrom, spinnerTo;
    private TextView tvResult;
    private String[] units = {"Mètre", "Kilomètre", "Centimètre", "Millimètre", "Mile", "Yard", "Pied", "Pouce"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_longueur);

        etInput = findViewById(R.id.etInput);
        spinnerFrom = findViewById(R.id.spinnerFrom);
        spinnerTo = findViewById(R.id.spinnerTo);
        tvResult = findViewById(R.id.tvResult);
        Button btnConvert = findViewById(R.id.btnConvert);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, units);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFrom.setAdapter(adapter);
        spinnerTo.setAdapter(adapter);

        btnConvert.setOnClickListener(v -> convertLength());
    }

    private void convertLength() {
        String inputStr = etInput.getText().toString();
        if (inputStr.isEmpty()) {
            tvResult.setText("Résultat: Entrez une valeur");
            return;
        }

        double input = Double.parseDouble(inputStr);
        String fromUnit = spinnerFrom.getSelectedItem().toString();
        String toUnit = spinnerTo.getSelectedItem().toString();

        double meters = 0;
        switch (fromUnit) {
            case "Mètre": meters = input; break;
            case "Kilomètre": meters = input * 1000; break;
            case "Centimètre": meters = input / 100; break;
            case "Millimètre": meters = input / 1000; break;
            case "Mile": meters = input * 1609.34; break;
            case "Yard": meters = input * 0.9144; break;
            case "Pied": meters = input * 0.3048; break;
            case "Pouce": meters = input * 0.0254; break;
        }

        double result = 0;
        switch (toUnit) {
            case "Mètre": result = meters; break;
            case "Kilomètre": result = meters / 1000; break;
            case "Centimètre": result = meters * 100; break;
            case "Millimètre": result = meters * 1000; break;
            case "Mile": result = meters / 1609.34; break;
            case "Yard": result = meters / 0.9144; break;
            case "Pied": result = meters / 0.3048; break;
            case "Pouce": result = meters / 0.0254; break;
        }

        tvResult.setText(String.format("Résultat: %.4f %s", result, toUnit));
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_calculatrice) {
            startActivity(new Intent(this, MainActivity.class));
        } else if (id == R.id.menu_temperature) {
            startActivity(new Intent(this, TemperatureActivity.class));
        } else if (id == R.id.menu_devise) {
            startActivity(new Intent(this, DeviseActivity.class));
        }
        return super.onOptionsItemSelected(item);
    }
}