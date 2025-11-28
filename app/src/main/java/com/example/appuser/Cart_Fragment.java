package com.example.appuser;

import static android.content.ContentValues.TAG;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.preference.PreferenceManager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.google.android.material.button.MaterialButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class Cart_Fragment extends Fragment {
TextView subvalue,totalvalue;
    private RecyclerView mRecyclerView;
    private CartAdapter mAdapter;
    private DatabaseReference mDatabase;
    private TextView total;
    private Button placeOrder;
    MaterialButton place0;

    @SuppressLint("WrongViewCast")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_cart, container, false);

        // Find total TextView
        total = view.findViewById(R.id.total); // Ensure the ID is correct in the layout
        subvalue = view.findViewById(R.id.subtotal_price);
        totalvalue = view.findViewById(R.id.total);
        place0 = view.findViewById(R.id.placeO);


        // Setup Firebase and RecyclerView
        mDatabase = FirebaseDatabase.getInstance().getReference();
        mRecyclerView = view.findViewById(R.id.recyclerview_cart);
        mRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));



        place0.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), PlaceOrderActivity.class);
            startActivity(intent);
        });

        // Get user email safely
        String userEmail = retrieveFromSharedPreferences();

        // Initialize adapter and attach to RecyclerView
        mAdapter = new CartAdapter(new ArrayList<>(), requireContext(), userEmail);
        mRecyclerView.setAdapter(mAdapter);

        // Load data from Firebase
        fetchDataAndPopulateRecyclerView(userEmail);

        return view;
    }

    private void fetchDataAndPopulateRecyclerView(String userEmail) {
        if (userEmail.isEmpty()) {
            Log.e(TAG, "User email not found in SharedPreferences.");
            return;
        }

        String modifiedEmail = userEmail.replace(".", "_");

        mDatabase.child("AppUser/buy/" + modifiedEmail).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                if (dataSnapshot.exists()) {
                    for (DataSnapshot itemSnapshot : dataSnapshot.getChildren()) {
                        String itemName = itemSnapshot.child("name").getValue(String.class);
                        String itemPrice = itemSnapshot.child("price").getValue(String.class);
                        String imageUrl = itemSnapshot.child("image").getValue(String.class); // Get Image URL

                        mAdapter.addItem(new ModelItem(itemName, itemPrice, imageUrl));
                    }

                    // ✅ Set total after loading all items
                    String Subvalue = mAdapter.getTotalPriceString();
                    subvalue.setText("₹" + Subvalue);
                    String totalAmount = mAdapter.getTotalPriceString();
                    int total1=Integer.parseInt(totalAmount)+50;

                    totalvalue.setText("₹" + total1);

                    saveDataToSharedPreferences(String.valueOf(total1), userEmail);

                } else {
                    Log.d(TAG, "No items found.");
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError databaseError) {
                Log.e(TAG, "Error fetching data: " + databaseError.getMessage());
            }
        });
    }

    private String retrieveFromSharedPreferences() {
        Context context = getContext();
        if (context == null) {
            Log.e(TAG, "Context is null while retrieving SharedPreferences.");
            return "";
        }
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(context);
        return preferences.getString("email", "");
    }

    private void saveDataToSharedPreferences(String totalPrice, String email) {
        Context context = getContext();
        if (context == null) {
            Log.e(TAG, "Context is null while saving to SharedPreferences.");
            return;
        }
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(context);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putString("totalPrice", totalPrice);
        editor.putString("userEmail", email);
        editor.apply();
    }
}