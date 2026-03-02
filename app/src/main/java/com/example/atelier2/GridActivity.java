package com.example.atelier2;

import android.os.Bundle;
import android.widget.GridView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class GridActivity extends AppCompatActivity {

    GridView gridView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_grid);

        gridView = findViewById(R.id.gridView);

        String[] countries = {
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
        };

        int[] images = {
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
        };

        MyAdapter adapter = new MyAdapter(this, countries, images);
        gridView.setAdapter(adapter);

        gridView.setOnItemClickListener((parent, view, position, id) -> {
            Toast.makeText(this, countries[position], Toast.LENGTH_SHORT).show();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}