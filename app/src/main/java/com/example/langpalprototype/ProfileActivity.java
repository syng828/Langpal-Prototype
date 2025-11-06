package com.example.langpalprototype;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;

public class ProfileActivity extends AppCompatActivity {
    private ImageButton homeButton,chatButton,profileButton;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.profile);
        ImageButton homeButton = findViewById(R.id.home_button);
        ImageButton chatButton = findViewById(R.id.chat_button);
        ImageButton profileButton = findViewById(R.id.profile_button);

        homeButton.setOnClickListener(v -> startActivity(new Intent(this, MainActivity.class)));
        chatButton.setOnClickListener(v -> startActivity(new Intent(this, ChatActivity.class)));
        profileButton.setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));
    }
}