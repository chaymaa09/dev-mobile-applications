package com.example.atelier2;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;

import androidx.cardview.widget.CardView;
import androidx.gridlayout.widget.GridLayout;

import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class NumbersActivity extends AppCompatActivity {
    GridLayout container;
    Button btn_home;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_numbers);


        int[] images = {
                R.drawable.i1,
                R.drawable.i2,
                R.drawable.i3,
                R.drawable.i4,
                R.drawable.i5,
                R.drawable.i6,
                R.drawable.i7,
                R.drawable.i8,
                R.drawable.i9
        };

        int[] sounds = {
                R.raw.a1,
                R.raw.a2,
                R.raw.a3,
                R.raw.a4,
                R.raw.a5,
                R.raw.a6,
                R.raw.a7,
                R.raw.a8,
                R.raw.a9
        };

        container = findViewById(R.id.container);
        final MediaPlayer[] memory = {null};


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
            params.height = 700;
            params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
            params.setMargins(16, 16, 16, 16);
            cardView.setLayoutParams(params);


            int index = i;
            imageView.setOnClickListener( new View.OnClickListener() {
                  @Override
                  public void onClick(View v) {
                      if (memory[0] != null) {
                          memory[0].stop();
                          memory[0].release();
                          memory[0] = null;
                      }
                      try {
                          memory[0] = MediaPlayer.create(NumbersActivity.this, sounds[index]);
                          memory[0].start();
                          memory[0].setOnCompletionListener(mp -> {
                              mp.release();
                              memory[0] = null;
                          });
                      } catch (Exception e) {
                          e.printStackTrace();
                      }

                  }
            });
            container.addView(cardView);
        }

        btn_home = findViewById(R.id.btn_home);
        Intent intent = new Intent(getApplicationContext(), MainActivity.class);
        btn_home.setOnClickListener(
                new View.OnClickListener()
                {
                    @Override
                    public void onClick(View v)
                    {
                        startActivity(intent);
                    }
                }
        );

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}