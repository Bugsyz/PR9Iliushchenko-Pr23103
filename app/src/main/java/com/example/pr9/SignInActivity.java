package com.example.pr9;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class SignInActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);

        Button signInButton = findViewById(R.id.buttonSignIn);
        EditText loginField = findViewById(R.id.editTextLogin);
        EditText passwordField = findViewById(R.id.editTextPassword);

        signInButton.setOnClickListener(v -> {
            String login = loginField.getText().toString().trim();
            String password = passwordField.getText().toString().trim();

            if (!login.isEmpty() && !password.isEmpty()) {
                Toast.makeText(SignInActivity.this, "Вход выполнен", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(SignInActivity.this, MainActivity2.class));
                finish();
            } else {
                Toast.makeText(SignInActivity.this, "Заполните все поля", Toast.LENGTH_SHORT).show();
            }
        });
    }
}