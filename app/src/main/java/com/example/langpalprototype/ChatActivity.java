package com.example.langpalprototype;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ChatActivity extends AppCompatActivity {
    private ImageButton homeButton, chatButton, profileButton;
    private RecyclerView recyclerView;
    private ConversationAdapter adapter;
    private List<Conversation> conversationList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.conversation);
        ImageButton homeButton = findViewById(R.id.home_button);
        ImageButton chatButton = findViewById(R.id.chat_button);
        ImageButton profileButton = findViewById(R.id.profile_button);

        homeButton.setOnClickListener(v -> startActivity(new Intent(this, MainActivity.class)));
        chatButton.setOnClickListener(v -> startActivity(new Intent(this, ChatActivity.class)));
        profileButton.setOnClickListener(v -> startActivity(new Intent(this, ProfileActivity.class)));

        recyclerView = findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Sample data
        conversationList = new ArrayList<>();
        conversationList.add(new Conversation("Alice", "Level: 100", R.drawable.person_black));
        conversationList.add(new Conversation("Bob", "Level: 50", R.drawable.person_black));
        conversationList.add(new Conversation("Charlie", "Level: 75", R.drawable.person_black));

        adapter = new ConversationAdapter(this, conversationList);
        recyclerView.setAdapter(adapter);
    }
}