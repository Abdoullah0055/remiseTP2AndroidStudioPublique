package com.example.travail_pratique_2;

import android.content.Intent;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import java.util.ArrayList;

public class Activity3 extends AppCompatActivity {

    private MediaPlayer musiqueDeFond;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_3);

        // musique fond
        musiqueDeFond = MediaPlayer.create(this, R.raw.activity1);
        musiqueDeFond.setLooping(true);
        musiqueDeFond.start();

        TextView heroStatsTextView = findViewById(R.id.hero_stats);
        LinearLayout monsterListLayout = findViewById(R.id.monster_list);
        Button buttonActivity4 = findViewById(R.id.button_activity4);

        Intent intent = getIntent();
        String nomChevalier = intent.getStringExtra("nomChevalier");
        String genreChevalier = intent.getStringExtra("genreChevalier");
        ArrayList<Monstre> monstres = (ArrayList<Monstre>) getIntent().getSerializableExtra("listeDeMonstres");

        // definir genre hero
        Heros.Genre genre = (genreChevalier != null && genreChevalier.equalsIgnoreCase("Femme")) ? Heros.Genre.FEMME : Heros.Genre.HOMME;
        Heros hero = new Heros(nomChevalier, genre);
        heroStatsTextView.setText(hero.afficherEtat());

        // afficher monstres
        if (monstres != null) {
            for (Monstre monstre : monstres) {
                CardView cardView = new CardView(this);
                LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );
                cardParams.setMargins(16, 16, 16, 8);
                cardView.setLayoutParams(cardParams);
                cardView.setRadius(16);
                cardView.setCardElevation(8);
                cardView.setContentPadding(24, 24, 24, 24);
                cardView.setCardBackgroundColor(Color.parseColor("#FFA500"));

                TextView monsterTextView = new TextView(this);
                monsterTextView.setText(monstre.afficherEtat());
                monsterTextView.setTextSize(16);
                monsterTextView.setTextColor(Color.BLACK);

                cardView.addView(monsterTextView);
                monsterListLayout.addView(cardView);
            }
        }

        // click bouton activity4
        buttonActivity4.setOnClickListener(v -> {
            Intent intent2 = new Intent(Activity3.this, Activity4.class);
            intent2.putExtra("heros", hero);
            intent2.putExtra("listeDeMonstres", monstres);
            startActivity(intent2);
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
