package com.example.tsdmh_7s21_252_p3p1_amm;

import android.annotation.SuppressLint;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;

public class MainActivity extends AppCompatActivity {

    private SeekBar skb1, skb2, skb3;
    private EditText et1, et2, et3;
    private SwitchCompat sch1;
    private ConstraintLayout mainLayout;

    private boolean isUpdatingFromCode = false;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mainLayout = findViewById(R.id.main);
        sch1 = findViewById(R.id.sch1);

        skb1 = findViewById(R.id.skb1);
        skb2 = findViewById(R.id.skb2);
        skb3 = findViewById(R.id.skb3);

        et1 = findViewById(R.id.et1);
        et2 = findViewById(R.id.et2);
        et3 = findViewById(R.id.et3);

        setupSeekBarListeners();
        setupEditTextListeners();
        setupSwitchListener();

        updateUI();
    }

    private void setupSeekBarListeners() {
        SeekBar.OnSeekBarChangeListener listener = new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if (fromUser) {
                    updateUI();
                }
            }

            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        };

        skb1.setOnSeekBarChangeListener(listener);
        skb2.setOnSeekBarChangeListener(listener);
        skb3.setOnSeekBarChangeListener(listener);
    }

    private void setupEditTextListeners() {
        TextWatcher textWatcher = new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (isUpdatingFromCode) return;

                View focusedView = getCurrentFocus();
                if (focusedView == null) return;

                try {
                    int value = s.length() > 0 ? Integer.parseInt(s.toString()) : 0;
                    if (value > 255) value = 255;

                    isUpdatingFromCode = true;
                    if (focusedView.getId() == R.id.et1) {
                        skb1.setProgress(value);
                    } else if (focusedView.getId() == R.id.et2) {
                        skb2.setProgress(value);
                    } else if (focusedView.getId() == R.id.et3) {
                        skb3.setProgress(value);
                    }
                    isUpdatingFromCode = false;

                    updateUI();

                } catch (NumberFormatException e) {
                }
            }
        };

        et1.addTextChangedListener(textWatcher);
        et2.addTextChangedListener(textWatcher);
        et3.addTextChangedListener(textWatcher);
    }

    private void setupSwitchListener() {
        sch1.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                updateUI();
                Toast.makeText(MainActivity.this, "Fondo en tiempo real activado", Toast.LENGTH_SHORT).show();
            } else {
                mainLayout.setBackgroundColor(Color.TRANSPARENT); // Quita el color de fondo
                Toast.makeText(MainActivity.this, "Fondo desactivado", Toast.LENGTH_SHORT).show();
            }
        });
    }
    private void updateUI() {
        isUpdatingFromCode = true;

        int red = skb1.getProgress();
        int green = skb2.getProgress();
        int blue = skb3.getProgress();

        et1.setText(String.valueOf(red));
        et2.setText(String.valueOf(green));
        et3.setText(String.valueOf(blue));

        et1.setSelection(et1.length());
        et2.setSelection(et2.length());
        et3.setSelection(et3.length());

        if (sch1.isChecked()) {
            int color = Color.rgb(red, green, blue);
            mainLayout.setBackgroundColor(color);
        }

        isUpdatingFromCode = false;
    }
}
