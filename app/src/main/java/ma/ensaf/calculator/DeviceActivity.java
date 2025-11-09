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

public class DeviseActivity extends AppCompatActivity {

    private EditText etInput;
    private Spinner spinnerFrom, spinnerTo;
    private TextView tvResult;
    private String[] units = {"USD", "EUR", "MAD", "GBP", "JPY", "CAD"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_devise);

        etInput = findViewById(R.id.etInput);
        spinnerFrom = findViewById(R.id.spinnerFrom);
        spinnerTo = findViewById(R.id.spinnerTo);
        tvResult = findViewById(R.id.tvResult);
        Button btnConvert = findViewById(R.id.btnConvert);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, units);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFrom.setAdapter(adapter);
        spinnerTo.setAdapter(adapter);

        btnConvert.setOnClickListener(v -> convertCurrency());
    }

    private void convertCurrency() {
        String inputStr = etInput.getText().toString();
        if (inputStr.isEmpty()) {
            tvResult.setText("Résultat: Entrez une valeur");
            return;
        }

        double input = Double.parseDouble(inputStr);
        String fromUnit = spinnerFrom.getSelectedItem().toString();
        String toUnit = spinnerTo.getSelectedItem().toString();

        // Conversion vers USD d'abord
        double usd = 0;
        switch (fromUnit) {
            case "USD": usd = input; break;
            case "EUR": usd = input * 1.08; break;
            case "MAD": usd = input * 0.10; break;
            case "GBP": usd = input * 1.27; break;
            case "JPY": usd = input * 0.0067; break;
            case "CAD": usd = input * 0.74; break;
        }

        // Conversion de USD vers devise cible
        double result = 0;
        switch (toUnit) {
            case "USD": result = usd; break;
            case "EUR": result = usd / 1.08; break;
            case "MAD": result = usd / 0.10; break;
            case "GBP": result = usd / 1.27; break;
            case "JPY": result = usd / 0.0067; break;
            case "CAD": result = usd / 0.74; break;
        }

        tvResult.setText(String.format("Résultat: %.2f %s", result, toUnit));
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
        } else if (id == R.id.menu_longueur) {
            startActivity(new Intent(this, LongueurActivity.class));
        } else if (id == R.id.menu_temperature) {
            startActivity(new Intent(this, TemperatureActivity.class));
        }
        return super.onOptionsItemSelected(item);
    }
}