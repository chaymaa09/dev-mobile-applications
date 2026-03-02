package com.example.atelier2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class App_ListGridSpinner extends AppCompatActivity {
    Button List;
    Button Grid;
    Button Spinner;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_app_list_grid_spinner);

        List = findViewById(R.id.List);
        Grid = findViewById(R.id.Grid);
        Spinner = findViewById(R.id.Spinner);

        Intent intent = new Intent(getApplicationContext(), ListActivity.class);
        Intent intent2 = new Intent(getApplicationContext(), GridActivity.class);
        List.setOnClickListener(v -> startActivity(intent));
        Grid.setOnClickListener(v -> startActivity(intent2));


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}