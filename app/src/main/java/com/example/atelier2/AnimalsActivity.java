package com.example.atelier2;

import android.content.Intent;
import android.os.Bundle;

import androidx.cardview.widget.CardView;
import androidx.gridlayout.widget.GridLayout;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AnimalsActivity extends AppCompatActivity {

    GridLayout container;
    Button btn_home;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_animals);

        String[] animalNames = {
                "Cat", "Elephant", "Dog", "Horse", "Koala",
                "Lion", "Panda", "Rabbit", "Chicken"
        };

        int[] images = {
                R.drawable.icat,
                R.drawable.ielephant,
                R.drawable.idog,
                R.drawable.ihorse,
                R.drawable.ikoala,
                R.drawable.ilion,
                R.drawable.ipanda,
                R.drawable.irabbit,
                R.drawable.ichicken
        };

        btn_home = findViewById(R.id.btn_home);
        btn_home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(intent);
            }
        });




        container = findViewById(R.id.animal_container);
        for (int i = 0; i < images.length; i++) {
            CardView cardView = new CardView(this);
            cardView.setRadius(12);
            cardView.setCardElevation(12);

            ImageView imageView = new ImageView(getApplicationContext());
            imageView.setImageResource(images[i]);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);

            CardView.LayoutParams imageParams = new CardView.LayoutParams(
                    CardView.LayoutParams.MATCH_PARENT,
                    CardView.LayoutParams.MATCH_PARENT
            );
            imageView.setLayoutParams(imageParams);
            cardView.addView(imageView);

            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = 400;
            params.height = 500;
            params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
            params.setMargins(16, 16, 16, 16);
            cardView.setLayoutParams(params);

            int index = i;

            imageView.setOnClickListener(v -> {
                Intent intent = new Intent(getApplicationContext(), AnimalPage.class);
                intent.putExtra("animal_name", animalNames[index]);
                intent.putExtra("animal_video_index", index);

                startActivity(intent);
            });

            container.addView(cardView);


        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}