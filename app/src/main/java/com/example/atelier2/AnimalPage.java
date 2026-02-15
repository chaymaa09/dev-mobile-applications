package com.example.atelier2;

import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;

public class AnimalPage extends AppCompatActivity {
    VideoView video;
    Button btn_back;
    ImageView thumbnail;
    Button btnPlay;

    int[] videos = {
            R.raw.vcat,
            R.raw.velephant,
            R.raw.vdog,
            R.raw.vhorse,
            R.raw.vkoala,
            R.raw.vlion,
            R.raw.vpanda,
            R.raw.vrabbit,
            R.raw.vchicken
    };

    String[] animalNames = {
            "Cat", "Elephant", "Dog", "Horse", "Koala",
            "Lion", "Panda", "Rabbit", "Chicken"
    };

    String[] animalDescriptions = {
            "Cats are small, furry animals that love to play and nap. They have sharp claws, soft whiskers, and can make a purring sound when they are happy. Cats are curious and often explore everything around them.",
            "Elephants are the largest land animals on Earth. They have long trunks, big ears, and strong tusks. Elephants are very smart and live in families called herds. They love to splash water and enjoy eating grass and fruits.",
            "Dogs are friendly animals that love to play with humans. They have sharp noses and can hear very well. Dogs can be trained to help people, play fetch, or guard homes. They are loyal and love to wag their tails when happy.",
            "Horses are strong and fast animals often used for riding or pulling carts. They have long tails, shiny coats, and powerful legs. Horses enjoy running in fields and can form strong bonds with humans.",
            "Koalas are cute, fluffy animals that live in trees. They eat mostly eucalyptus leaves and sleep a lot during the day. Koalas have soft gray fur and round ears, and they spend most of their lives resting in the treetops.",
            "Lions are big cats known as the “king of the jungle.” Male lions have a thick mane, and they live in groups called prides. Lions are strong hunters and spend much of their day resting in the sun.",
            "Pandas are black-and-white bears that love eating bamboo. They are gentle and enjoy climbing trees or rolling around. Pandas spend a lot of time eating and resting, making them very relaxed and adorable animals.",
            "Rabbits are small, soft animals with long ears and twitchy noses. They hop around and love to eat vegetables like carrots. Rabbits are gentle and make good pets, often living in burrows or grassy areas.",
            "Chickens are birds that live on farms and lay eggs. They can be noisy, cluck around, and peck at food on the ground. Chickens have feathers of many colors and are social, often moving together in groups called flocks."
    };



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_animal_page);



        // The home button
        btn_back = findViewById(R.id.btn_back);
        btn_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), AnimalsActivity.class);
                startActivity(intent);
            }
        });

        // The title
        TextView animalName = findViewById(R.id.animal_name);
        String name = getIntent().getStringExtra("animal_name");
        animalName.setText(name);

        // Video View
        video = findViewById(R.id.videoView);
        int index = getIntent().getIntExtra("animal_video_index", 0);
        int videoId = videos[index];

        // Thumbnail
        thumbnail = findViewById(R.id.thumbnail);

        // the controller
        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(video);
        mediaController.setPrevNextListeners(
                v -> {
                    playNextVideo();
                },
                v -> {
                    playPreviousVideo();
                }
        );
        video.setMediaController(mediaController);

        Uri videoUri = Uri.parse("android.resource://" + getPackageName() + "/" + videoId);
        video.setVideoURI(videoUri);

        MediaMetadataRetriever retriever = new MediaMetadataRetriever();
        try {
            retriever.setDataSource(this, videoUri);
            Bitmap bitmap = retriever.getFrameAtTime(3_000_000, MediaMetadataRetriever.OPTION_CLOSEST_SYNC);
            thumbnail.setImageBitmap(bitmap);
            retriever.release();
        } catch (IOException e) {
            e.printStackTrace();
        }

        btnPlay = findViewById(R.id.btn_play);
        btnPlay.setOnClickListener(v -> {
            video.start();
            thumbnail.setVisibility(View.GONE);
            btnPlay.setVisibility(View.GONE);
            mediaController.show();
        });

        // description
        TextView description = findViewById(R.id.description);
        description.setText(animalDescriptions[index]);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void playNextVideo() {
        int n = videos.length;
        int index = getIntent().getIntExtra("animal_video_index", 0);
        index = (index + 1) % n;
        Intent intent = new Intent(getApplicationContext(), AnimalPage.class);
        intent.putExtra("animal_name", animalNames[index]);
        intent.putExtra("animal_video_index", index);
        startActivity(intent);
    }

    private void playPreviousVideo() {
        int n = videos.length;
        int index = getIntent().getIntExtra("animal_video_index", 0);
        index = (index - 1 + n) % n;
        Intent intent = new Intent(getApplicationContext(), AnimalPage.class);
        intent.putExtra("animal_name", animalNames[index]);
        intent.putExtra("animal_video_index", index);
        startActivity(intent);
    }


}
