package com.example.pr9;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

public class MostpopsongsActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mostpopsongs);

        LinearLayout habibSongItem = findViewById(R.id.habib_1);

        habibSongItem.setOnClickListener(v -> {
            Intent intent = new Intent(MostpopsongsActivity.this, Habib_yagodka_Activity.class);
            startActivity(intent);
        });
    }
}