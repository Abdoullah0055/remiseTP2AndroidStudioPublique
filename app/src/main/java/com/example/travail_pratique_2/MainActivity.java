package com.example.travail_pratique_2;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText edtNom;
    private RadioGroup radioGroupGenre;
    private Button btnGuerre;
    private MediaPlayer musiqueDeFond;
    private ImageView imageChevalier;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // musique fond
        musiqueDeFond = MediaPlayer.create(this, R.raw.activity1);
        musiqueDeFond.setLooping(true);
        musiqueDeFond.start();

        // refs elements
        edtNom = findViewById(R.id.edtNom);
        radioGroupGenre = findViewById(R.id.radioGroupGenre);
        btnGuerre = findViewById(R.id.btnGuerre);
        imageChevalier = findViewById(R.id.imgKnight);

        // changer image selon genre
        radioGroupGenre.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.radioFemme) {
                imageChevalier.setImageResource(R.drawable.redknight);
            } else if (checkedId == R.id.radioHomme) {
                imageChevalier.setImageResource(R.drawable.darkknight);
            }
        });

        // click bouton guerre
        btnGuerre.setOnClickListener(v -> {
            String nomChevalier = edtNom.getText().toString().trim();
            int boutonChoisi = radioGroupGenre.getCheckedRadioButtonId();
            if (boutonChoisi == -1) {
                Toast.makeText(MainActivity.this, "Veuillez choisir un genre", Toast.LENGTH_SHORT).show();
                return;
            }
            RadioButton boutonRadioSelectionner = findViewById(boutonChoisi);
            String genreChevalier = boutonRadioSelectionner.getText().toString();

            // passer info a activity2
            Intent intent = new Intent(MainActivity.this, Activity2.class);
            intent.putExtra("nomChevalier", nomChevalier);
            intent.putExtra("genreChevalier", genreChevalier);
            startActivity(intent);
        });
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (musiqueDeFond != null && musiqueDeFond.isPlaying()) {
            musiqueDeFond.pause();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (musiqueDeFond != null && !musiqueDeFond.isPlaying()) {
            musiqueDeFond.start();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (musiqueDeFond != null) {
            musiqueDeFond.release();
            musiqueDeFond = null;
        }
    }
}
