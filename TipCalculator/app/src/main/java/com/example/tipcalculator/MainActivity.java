package com.example.tipcalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.tipcalculator.databinding.ActivityMainBinding;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding mainBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars()
                            | WindowInsetsCompat.Type.ime());

            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);

            return insets;
        });

        TextWatcher textWatcher = new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start,
                                          int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start,
                                      int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };

        mainBinding.editTextBill.addTextChangedListener(textWatcher);

        mainBinding.editTextPercentage.addTextChangedListener(textWatcher);

        mainBinding.switchRound.setOnCheckedChangeListener((compoundButton, b) -> {
            calculateTip();
        });

        calculateTip();
    }

    void calculateTip() {

        String bill = mainBinding.editTextBill.getText().toString().trim();

        String percentage = mainBinding.editTextPercentage.getText().toString().trim();

        BigDecimal amount = readNumber(bill);
        BigDecimal rate = readNumber(percentage);

        BigDecimal tip = amount.multiply(rate).movePointLeft(2);

        if (mainBinding.switchRound.isChecked()) {
            tip = tip.setScale(0, RoundingMode.CEILING);
        }

        String result = NumberFormat.getCurrencyInstance(Locale.US).format(tip);

        mainBinding.textTip.setText("Tip Amount: " + result);
    }

    BigDecimal readNumber(String text) {

        try {
            BigDecimal number = new BigDecimal(text
                    .replace(',', '.')
                    .replace('٫', '.'));

            if (number.signum() < 0) {
                return BigDecimal.ZERO;
            }

            return number;

        } catch (NumberFormatException e) {
            return BigDecimal.ZERO;
        }
    }
}