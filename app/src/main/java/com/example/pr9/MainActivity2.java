package com.example.pr9;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

public class MainActivity2 extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        Button buttonLocation1 = findViewById(R.id.buttonLocation1);
        Button buttonLocation2 = findViewById(R.id.buttonLocation2);
        Button buttonLocation3 = findViewById(R.id.buttonLocation3);
        Button buttonLocation4 = findViewById(R.id.buttonLocation4);
        Button buttonLocation5 = findViewById(R.id.buttonLocation5);
        Button buttonBack = findViewById(R.id.buttonBack);

        buttonLocation1.setOnClickListener(v -> Toast.makeText(this, "Карта: Место 1 — Центральный парк", Toast.LENGTH_LONG).show());
        buttonLocation2.setOnClickListener(v -> Toast.makeText(this, "Карта: Место 2 — Торговый центр", Toast.LENGTH_LONG).show());
        buttonLocation3.setOnClickListener(v -> Toast.makeText(this, "Карта: Место 3 — Кинотеатр Галактика", Toast.LENGTH_LONG).show());
        buttonLocation4.setOnClickListener(v -> Toast.makeText(this, "Карта: Место 4 — Ресторан Уютный уголок", Toast.LENGTH_LONG).show());
        buttonLocation5.setOnClickListener(v -> Toast.makeText(this, "Карта: Место 5 — Библиотека им. Ленина.", Toast.LENGTH_LONG).show());

        buttonBack.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity2.this, SignInActivity.class));
            finish();
        });
    }
}