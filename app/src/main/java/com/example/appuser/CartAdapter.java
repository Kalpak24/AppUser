package com.example.appuser;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.ViewHolder> {

    private ArrayList<ModelItem> itemList;
    private Context context;
    private DatabaseReference mDatabase;
    private String userEmail;

    public CartAdapter(ArrayList<ModelItem> itemList, Context context, String userEmail) {
        this.itemList = itemList;
        this.context = context;
        this.userEmail = userEmail.replace(".", "_"); // Modify email for Firebase
        mDatabase = FirebaseDatabase.getInstance().getReference();
    }

    public void addItem(ModelItem item) {
        itemList.add(item);
        notifyItemInserted(itemList.size() - 1);
    }

    // ✅ Remove item from Firebase & RecyclerView
    private void removeItem(int position, ModelItem item) {
        String itemName = item.getName();

        mDatabase.child("AppUser/buy").child(userEmail)
                .orderByChild("name").equalTo(itemName)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                        for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                            snapshot.getRef().removeValue();
                        }
                        itemList.remove(position);
                        notifyItemRemoved(position);
                        notifyItemRangeChanged(position, itemList.size());
                        Toast.makeText(context, "Item removed", Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError databaseError) {
                        Toast.makeText(context, "Failed to delete item", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    public String getTotalPriceString() {
        int total = 0;
        for (ModelItem item : itemList) {
            try {
                String cleanPrice = item.getPrice().replaceAll("[^\\d]", "");
                int price = Integer.parseInt(cleanPrice);
                total += price;
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        return String.valueOf(total);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.cart_look, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ModelItem item = itemList.get(position);
        holder.itemNameTextView.setText(item.getName());
        holder.itemPriceTextView.setText("₹" + item.getPrice());

        // ✅ Load Image using Glide
        Glide.with(context)
                .load(item.getImageUrl()) // Load from Firebase URL
                .placeholder(R.drawable.plant23) // Add a placeholder image
                .into(holder.itemImageView);

        // Handle delete button click
        holder.deleteItem.setOnClickListener(v -> removeItem(position, item));
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView itemNameTextView, itemPriceTextView;
        ImageView itemImageView, deleteItem;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            itemNameTextView = itemView.findViewById(R.id.sh_buy_name);
            itemPriceTextView = itemView.findViewById(R.id.sh_buy_price);
            itemImageView = itemView.findViewById(R.id.sh_buy_image); // Ensure ID matches XML
            deleteItem = itemView.findViewById(R.id.delete_cart);
        }
    }
}