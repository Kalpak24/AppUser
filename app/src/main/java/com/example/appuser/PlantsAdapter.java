package com.example.appuser;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.FirebaseDatabase;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class PlantsAdapter extends RecyclerView.Adapter<PlantsAdapter.ViewHolderPlants> {

    private ArrayList<PlantsModel> plant_list;
    private Context plants_context;
    private FirebaseDatabase database;

    public PlantsAdapter(ArrayList<PlantsModel> plant_list, Context plants_context) {
        this.plant_list = plant_list;
        this.plants_context = plants_context;
        this.database = FirebaseDatabase.getInstance();
    }

    @NonNull
    @Override
    public PlantsAdapter.ViewHolderPlants onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(plants_context).inflate(R.layout.plants_look, parent, false);
        return new ViewHolderPlants(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlantsAdapter.ViewHolderPlants holder, int position) {
        PlantsModel model = plant_list.get(position);
        holder.sh_plant_name.setText(model.getName());
        holder.sh_plant_price.setText(model.getPrice());

        // Load images using Picasso
        Picasso.get().load(model.getImage()).placeholder(R.drawable.ic_launcher_background).into(holder.sh_plant_image);
        Picasso.get().load(model.getImage()).placeholder(R.drawable.ic_launcher_background).into(holder.sh_plant_image_bg);

        holder.itemView.setOnClickListener(v -> {
            // Start ItemDetailsActivity when an item is clicked
            Intent i = new Intent(plants_context, ItemDetailsActivity.class);
            i.putExtra("single_itm_image", model.getImage());
            i.putExtra("single_itm_headline", model.getName());
            i.putExtra("single_itm_price", model.getPrice());
//                i.putExtra("single_itm_brand", model.getItm_productBrand());
//                i.putExtra("single_itm_category", model.getItm_category());
            i.putExtra("single_itm_description", model.getDescription());
            plants_context.startActivity(i);
        });

        holder.plant_cart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Retrieve the email from shared preferences
                String userEmail = retrieveFromSharedPreferences(plants_context);

//                Toast.makeText(plants_context, userEmail, Toast.LENGTH_SHORT).show();
                if (userEmail.isEmpty()) {
                    Toast.makeText(plants_context, "User email not found!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Create a new CommanModel with details
                CommanModel commanModel = new CommanModel();
                commanModel.setName(model.getName());
                commanModel.setPrice(model.getPrice());
                commanModel.setImage(model.getImage());
                commanModel.setDescription(model.getDescription());
                String modified_email = userEmail.replace(".", "_");
                // Save item to the user's cart in Firebase
                database.getReference("AppUser").child("buy/" + modified_email).push().setValue(commanModel).addOnSuccessListener(new OnSuccessListener<Void>() {
                    @Override
                    public void onSuccess(Void unused) {
                        Toast.makeText(plants_context, "Item added to cart successfully!", Toast.LENGTH_SHORT).show();
                    }
                }).addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        Toast.makeText(plants_context, "Error occurred!", Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }

    @Override
    public int getItemCount() {
        return plant_list.size();
    }

    private String retrieveFromSharedPreferences(Context context) {
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(context);
        return preferences.getString("email", "");
    }

    public static class ViewHolderPlants extends RecyclerView.ViewHolder {
        TextView sh_plant_name, sh_plant_price;
        ImageView sh_plant_image, sh_plant_image_bg;
        Button plant_cart;

        public ViewHolderPlants(@NonNull View itemView) {
            super(itemView);
            sh_plant_name = itemView.findViewById(R.id.sh_plant_name);
            sh_plant_image = itemView.findViewById(R.id.sh_plant_image);
            sh_plant_image_bg = itemView.findViewById(R.id.sh_plant_image_bg);
            sh_plant_price = itemView.findViewById(R.id.sh_plant_price);
            plant_cart = itemView.findViewById(R.id.plant_cart);
        }
    }
}
