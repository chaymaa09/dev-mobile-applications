package com.example.atelier2;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class App_RecycleListGrid extends AppCompatActivity {
    Button List;
    Button Grid;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_app_recycle_list_grid);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setLogo(R.drawable.paw);
            getSupportActionBar().setDisplayUseLogoEnabled(true);
        }


        List = findViewById(R.id.List);
        Grid = findViewById(R.id.Grid);

        Intent intent = new Intent(getApplicationContext(), RecyclerListActivity.class);
        Intent intent2 = new Intent(getApplicationContext(), RecyclerGridActivity.class);
        List.setOnClickListener(v -> startActivity(intent));
        Grid.setOnClickListener(v -> startActivity(intent2));




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.text_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.itam_contact) {

            Intent intent = new Intent(App_RecycleListGrid.this, GridActivity.class);
            startActivity(intent);
            return true;
        }

        if (id == R.id.item_about) {

            Intent intent = new Intent(App_RecycleListGrid.this, ListActivity.class);
            startActivity(intent);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}