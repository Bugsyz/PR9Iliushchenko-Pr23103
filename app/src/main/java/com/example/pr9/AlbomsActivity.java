package com.example.pr9;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

public class AlbomsActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alboms);

        ImageView mostPopSongCover = findViewById(R.id.mostpopsong2020_1);

        mostPopSongCover.setOnClickListener(v -> {
            Intent intent = new Intent(AlbomsActivity.this, MostpopsongsActivity.class);
            startActivity(intent);
        });
    }
}