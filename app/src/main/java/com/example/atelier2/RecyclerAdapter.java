package com.example.atelier2;

import android.app.AlertDialog;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RecyclerAdapter extends RecyclerView.Adapter<RecyclerAdapter.ViewHolder> {
    Context context;
    ArrayList<String> countriesList;
    ArrayList<Object> imagesList;

    public RecyclerAdapter(Context context, ArrayList<String> countriesList, ArrayList<Object> imagesList) {
        this.context = context;
        this.countriesList = countriesList;
        this.imagesList = imagesList;
    }

    @Override
    @NonNull
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_recycler_card_view, parent, false);
        return new ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        holder.countryName.setText(countriesList.get(position));
        Object image = imagesList.get(position);
        if (image instanceof Integer) {
            holder.countryImage.setImageResource((Integer) image);
        } else if (image instanceof Uri) {
            holder.countryImage.setImageURI((Uri) image);
        }
        holder.itemView.setOnClickListener(v -> {
            Toast.makeText(context,
                    countriesList.get(position),
                    Toast.LENGTH_SHORT).show();
        });

        holder.buttonDelete.setOnClickListener(v -> {
            new AlertDialog.Builder(holder.itemView.getContext())
                    .setTitle("supprimer le pays")
                    .setMessage("Voulez-vous supprimer le pays " + countriesList.get(position) + "?")
                    .setPositiveButton("Oui", (dialog, which) -> {
                        countriesList.remove(position);
                        imagesList.remove(position);
                        notifyItemRemoved(position);
                        notifyItemRangeChanged(position, countriesList.size());
                    })
                    .setNegativeButton("No", (dialog, which) -> dialog.dismiss())
                    .show();
        });

    }

    @Override
    public int getItemCount() {
        return countriesList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView countryImage;
        TextView countryName;
        ImageButton buttonDelete;

        public ViewHolder(View itemView) {
            super(itemView);
            countryImage = itemView.findViewById(R.id.countryImage);
            countryName = itemView.findViewById(R.id.city_name);
            buttonDelete = itemView.findViewById(R.id.buttonDelete);
        }
    }
}
