package com.example.calculatriceapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvDisplay;
    private String currentNumber = "";
    private String operator = "";
    private double firstNumber = 0;
    private boolean isNewOperation = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);
        setupNumberButtons();
        setupOperatorButtons();
        setupControlButtons();
    }

    private void setupNumberButtons() {
        int[] ids = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};

        for (int id : ids) {
            findViewById(id).setOnClickListener(v -> {
                Button btn = (Button) v;
                if (isNewOperation) {
                    currentNumber = "";
                    isNewOperation = false;
                }
                currentNumber += btn.getText().toString();
                tvDisplay.setText(currentNumber);
            });
        }

        findViewById(R.id.btnDot).setOnClickListener(v -> {
            if (!currentNumber.contains(".")) {
                if (currentNumber.isEmpty()) currentNumber = "0";
                currentNumber += ".";
                tvDisplay.setText(currentNumber);
            }
        });
    }

    private void setupOperatorButtons() {
        findViewById(R.id.btnPlus).setOnClickListener(v -> setOperator("+"));
        findViewById(R.id.btnMinus).setOnClickListener(v -> setOperator("-"));
        findViewById(R.id.btnMultiply).setOnClickListener(v -> setOperator("×"));
        findViewById(R.id.btnDivide).setOnClickListener(v -> setOperator("÷"));

        findViewById(R.id.btnPercent).setOnClickListener(v -> {
            if (!currentNumber.isEmpty()) {
                double num = Double.parseDouble(currentNumber);
                currentNumber = String.valueOf(num / 100);
                tvDisplay.setText(currentNumber);
            }
        });

        findViewById(R.id.btnEquals).setOnClickListener(v -> calculateResult());
    }

    private void setupControlButtons() {
        findViewById(R.id.btnC).setOnClickListener(v -> {
            currentNumber = "";
            operator = "";
            firstNumber = 0;
            isNewOperation = true;
            tvDisplay.setText("0");
        });

        findViewById(R.id.btnDel).setOnClickListener(v -> {
            if (!currentNumber.isEmpty()) {
                currentNumber = currentNumber.substring(0, currentNumber.length() - 1);
                tvDisplay.setText(currentNumber.isEmpty() ? "0" : currentNumber);
            }
        });
    }

    private void setOperator(String op) {
        if (!currentNumber.isEmpty()) {
            if (!operator.isEmpty()) calculateResult();
            firstNumber = Double.parseDouble(currentNumber);
            operator = op;
            isNewOperation = true;
        }
    }

    private void calculateResult() {
        if (!currentNumber.isEmpty() && !operator.isEmpty()) {
            double secondNumber = Double.parseDouble(currentNumber);
            double result = 0;

            switch (operator) {
                case "+": result = firstNumber + secondNumber; break;
                case "-": result = firstNumber - secondNumber; break;
                case "×": result = firstNumber * secondNumber; break;
                case "÷":
                    if (secondNumber != 0) result = firstNumber / secondNumber;
                    else { tvDisplay.setText("Erreur"); return; }
                    break;
            }

            currentNumber = String.valueOf(result);
            if (currentNumber.endsWith(".0")) {
                currentNumber = currentNumber.substring(0, currentNumber.length() - 2);
            }
            tvDisplay.setText(currentNumber);
            operator = "";
            isNewOperation = true;
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_longueur) {
            startActivity(new Intent(this, LongueurActivity.class));
        } else if (id == R.id.menu_temperature) {
            startActivity(new Intent(this, TemperatureActivity.class));
        } else if (id == R.id.menu_devise) {
            startActivity(new Intent(this, DeviseActivity.class));
        }
        return super.onOptionsItemSelected(item);
    }
}