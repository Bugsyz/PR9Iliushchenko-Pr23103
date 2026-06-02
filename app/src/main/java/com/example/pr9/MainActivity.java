package com.example.pr9;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button buttonLogin = findViewById(R.id.ButtonLogin);
        buttonLogin.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AlbomsActivity.class);
            startActivity(intent);
        });

        Button buttonGoToSignIn = findViewById(R.id.buttonGoToSignIn);
        buttonGoToSignIn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SignInActivity.class);
            startActivity(intent);
        });
    }
}