package com.example.androiduitesting;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class ShowActivity extends AppCompatActivity {

    private TextView cityNameText;
    private Button backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show);

        cityNameText = findViewById(R.id.text_city_name);
        backButton = findViewById(R.id.button_back);

        String cityName = getIntent().getStringExtra("city_name");
        if (cityName != null) {
            cityNameText.setText(cityName);
        }

        backButton.setOnClickListener(v -> finish());
    }
}