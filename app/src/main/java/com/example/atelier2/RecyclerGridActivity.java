package com.example.atelier2;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.Arrays;

public class RecyclerGridActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_recycler_grid);

        RecyclerView recyclerView;

        ArrayList<String> countriesList = new ArrayList<>(Arrays.asList(
                "Maroc",
                "France",
                "Espagne",
                "Allemagne",
                "Royaume-Uni",
                "Belgique",
                "Thailand",
                "Japon",
                "Corée du Sud",
                "Inde",
                "Australie",
                "Russie",
                "Émirats arabes unis",
                "Italie"
        ));

        ArrayList<Object> imagesList = new ArrayList<>(Arrays.asList(
                R.drawable.maroc,
                R.drawable.france,
                R.drawable.espagne,
                R.drawable.allemagne,
                R.drawable.royaume_uni,
                R.drawable.belgique,
                R.drawable.thailand,
                R.drawable.japon,
                R.drawable.coreedusud,
                R.drawable.inde,
                R.drawable.australie,
                R.drawable.russie,
                R.drawable.emirats_arabes_unis,
                R.drawable.italie
        ));


        recyclerView = findViewById(R.id.listViewCountries);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.setAdapter(new RecyclerAdapter(this, countriesList, imagesList));

        // add button
        FloatingActionButton addButton = findViewById(R.id.addButtonList);

        addButton.setOnClickListener(v -> {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Add New City");

            final EditText editCityName = new EditText(this);
            editCityName.setHint("Enter city name");
            builder.setView(editCityName);

            builder.setPositiveButton("Add", (dialog, which) -> {

                String newCity = editCityName.getText().toString().trim();

                if (!newCity.isEmpty()) {

                    countriesList.add(newCity);
                    imagesList.add(R.drawable.belgique);

                    recyclerView.getAdapter()
                            .notifyItemInserted(countriesList.size() - 1);
                }
            });

            builder.setNegativeButton("Cancel", null);
            builder.show();
            });

        Button back = findViewById(R.id.btn_home_grid);
        back.setOnClickListener(v -> {
            Intent intent = new Intent(this, App_RecycleListGrid.class);
            startActivity(intent);
        });




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

}