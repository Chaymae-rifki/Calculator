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

public class TemperatureActivity extends AppCompatActivity {

    private EditText etInput;
    private Spinner spinnerFrom, spinnerTo;
    private TextView tvResult;
    private String[] units = {"Celsius", "Fahrenheit", "Kelvin"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_temperature);

        etInput = findViewById(R.id.etInput);
        spinnerFrom = findViewById(R.id.spinnerFrom);
        spinnerTo = findViewById(R.id.spinnerTo);
        tvResult = findViewById(R.id.tvResult);
        Button btnConvert = findViewById(R.id.btnConvert);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, units);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerFrom.setAdapter(adapter);
        spinnerTo.setAdapter(adapter);

        btnConvert.setOnClickListener(v -> convertTemperature());
    }

    private void convertTemperature() {
        String inputStr = etInput.getText().toString();
        if (inputStr.isEmpty()) {
            tvResult.setText("Résultat: Entrez une valeur");
            return;
        }

        double input = Double.parseDouble(inputStr);
        String fromUnit = spinnerFrom.getSelectedItem().toString();
        String toUnit = spinnerTo.getSelectedItem().toString();

        double celsius = 0;
        switch (fromUnit) {
            case "Celsius": celsius = input; break;
            case "Fahrenheit": celsius = (input - 32) * 5/9; break;
            case "Kelvin": celsius = input - 273.15; break;
        }

        double result = 0;
        switch (toUnit) {
            case "Celsius": result = celsius; break;
            case "Fahrenheit": result = (celsius * 9/5) + 32; break;
            case "Kelvin": result = celsius + 273.15; break;
        }

        tvResult.setText(String.format("Résultat: %.2f °%s", result,
                toUnit.equals("Celsius") ? "C" : toUnit.equals("Fahrenheit") ? "F" : "K"));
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
        } else if (id == R.id.menu_devise) {
            startActivity(new Intent(this, DeviseActivity.class));
        }
        return super.onOptionsItemSelected(item);
    }
}