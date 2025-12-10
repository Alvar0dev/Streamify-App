package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class Pantalla3Activity extends AppCompatActivity {

    private EditText usernameEditText;
    private EditText emailEditText;
    private EditText phoneEditText;
    private EditText passwordEditText;
    private EditText repeatPasswordEditText;

    private List<User> userList = new ArrayList<>();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pantalla_3);

        userList.add(new User("user", "usuario@gmail.com", "123456789", "1234"));

        usernameEditText = findViewById(R.id.editText_username);
        emailEditText = findViewById(R.id.editText_email);
        phoneEditText = findViewById(R.id.editText_phone);
        passwordEditText = findViewById(R.id.editText_password);
        repeatPasswordEditText = findViewById(R.id.editText_repeat_password);

        Button registerButton = findViewById(R.id.button_register);
        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = usernameEditText.getText().toString();
                String email = emailEditText.getText().toString();
                String phone = phoneEditText.getText().toString();
                String password = passwordEditText.getText().toString();
                String repeatPassword = repeatPasswordEditText.getText().toString();

                if (isUserAlreadyRegistered(email)) {
                    Toast.makeText(Pantalla3Activity.this, getString(R.string.toast_user_exists), Toast.LENGTH_SHORT).show();
                } else if (!password.equals(repeatPassword)) {
                    Toast.makeText(Pantalla3Activity.this, getString(R.string.toast_password_mismatch), Toast.LENGTH_SHORT).show();
                } else {
                    userList.add(new User(username, email, phone, password));
                    Intent intent = new Intent(Pantalla3Activity.this, Pantalla4Activity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                }
            }
        });
    }

    private boolean isUserAlreadyRegistered(String email) {
        for (User user : userList) {
            if (user.getEmail().equals(email)) {
                return true;
            }
        }
        return false;
    }

    private static class User {
        private String username;
        private String email;
        private String phone;
        private String password;

        public User(String username, String email, String phone, String password) {
            this.username = username;
            this.email = email;
            this.phone = phone;
            this.password = password;
        }

        public String getEmail() {
            return email;
        }
    }
}
