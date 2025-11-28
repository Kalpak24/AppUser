package com.example.appuser;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.database.*;
import java.util.ArrayList;

public class RequestActivity extends AppCompatActivity {

    private ArrayList<RequestModel> requestList;
    private RecyclerView recyclerView;
    private FirebaseDatabase firebaseDatabase;
    private RequestAdapter requestAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_request);

        // Ensure 'R.id.main' exists in XML, otherwise change to root layout ID
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Retrieve value from SharedPreferences
        String userEmail = retrieveFromSharedPreferences();
        if (userEmail.isEmpty()) {
            Toast.makeText(this, "User email not found!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Encode email to match Firebase key format
        String encodedEmail = userEmail.replace(".", "_");

        // Initialize Firebase & RecyclerView
        firebaseDatabase = FirebaseDatabase.getInstance();
        recyclerView = findViewById(R.id.recyclerview);
        requestList = new ArrayList<>();
        requestAdapter = new RequestAdapter(requestList, this);

        recyclerView.setLayoutManager(new GridLayoutManager(this, 1));
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setAdapter(requestAdapter);

        // Fetch data from Firebase
        firebaseDatabase.getReference().child("AppUser/request/" + encodedEmail)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        requestList.clear(); // Clear old data before adding new data
                        if (!snapshot.exists()) {
                            Toast.makeText(RequestActivity.this, "No requests found", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                            RequestModel requestModel = dataSnapshot.getValue(RequestModel.class);
                            if (requestModel != null) {
                                requestList.add(requestModel);
                            }
                        }
                        requestAdapter.notifyDataSetChanged();
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(RequestActivity.this, "Database Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private String retrieveFromSharedPreferences() {
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(this);
        return preferences.getString("email", "");
    }
}
