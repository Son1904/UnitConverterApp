package com.example.unitconverter;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import java.text.DecimalFormat;

public class MainActivity extends AppCompatActivity {

    private EditText editTextValueFrom;
    private EditText editTextValueTo;
    private Spinner spinnerFrom;
    private Spinner spinnerTo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextValueFrom = findViewById(R.id.editText_value_from);
        editTextValueTo = findViewById(R.id.editText_value_to);
        spinnerFrom = findViewById(R.id.spinner_from);
        spinnerTo = findViewById(R.id.spinner_to);
    }

    public void onConvertClick(View v) {
        String unitFrom = spinnerFrom.getSelectedItem().toString();
        String unitTo = spinnerTo.getSelectedItem().toString();
        String valueFromStr = editTextValueFrom.getText().toString();

        if (valueFromStr.isEmpty()) {
            Toast.makeText(this, getString(R.string.toast_please_enter_value), Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double valueFrom = Double.parseDouble(valueFromStr);
            double result = 0.0;

            switch (unitFrom) {
                case "Metre":
                    switch (unitTo) {
                        case "Metre": result = valueFrom; break;
                        case "Millimetre": result = valueFrom * 1000; break;
                        case "Mile": result = valueFrom * 0.000621371; break;
                        case "Foot": result = valueFrom * 3.28084; break;
                    }
                    break;
                case "Millimetre":
                    double valueInMetres_mm = valueFrom / 1000;
                    switch (unitTo) {
                        case "Metre": result = valueInMetres_mm; break;
                        case "Millimetre": result = valueFrom; break;
                        case "Mile": result = valueInMetres_mm * 0.000621371; break;
                        case "Foot": result = valueInMetres_mm * 3.28084; break;
                    }
                    break;
                case "Mile":
                    double valueInMetres_mile = valueFrom / 0.000621371;
                    switch (unitTo) {
                        case "Metre": result = valueInMetres_mile; break;
                        case "Millimetre": result = valueInMetres_mile * 1000; break;
                        case "Mile": result = valueFrom; break;
                        case "Foot": result = valueInMetres_mile * 3.28084; break;
                    }
                    break;
                case "Foot":
                    double valueInMetres_foot = valueFrom / 3.28084;
                    switch (unitTo) {
                        case "Metre": result = valueInMetres_foot; break;
                        case "Millimetre": result = valueInMetres_foot * 1000; break;
                        case "Mile": result = valueInMetres_foot * 0.000621371; break;
                        case "Foot": result = valueFrom; break;
                    }
                    break;
            }

            DecimalFormat decimalFormat = new DecimalFormat("#.######");
            editTextValueTo.setText(decimalFormat.format(result));

        } catch (NumberFormatException e) {
            Toast.makeText(this, getString(R.string.toast_invalid_input), Toast.LENGTH_SHORT).show();
        }
    }
}