package com.example.travail_pratique_2;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class Activity2 extends AppCompatActivity {

    private RadioGroup radioGroupMonstres;
    private Button btnSuivant;
    private EditText txtNbMonstres;
    private MediaPlayer musiqueDeFond;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_2);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main2), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // musique fond
        musiqueDeFond = MediaPlayer.create(this, R.raw.activity2);
        musiqueDeFond.setLooping(true);
        musiqueDeFond.start();

        // refs elements
        radioGroupMonstres = findViewById(R.id.radioGroup);
        btnSuivant = findViewById(R.id.btn_suivant);
        txtNbMonstres = findViewById(R.id.nb_monstres);

        // click bouton suivant
        btnSuivant.setOnClickListener(v -> {
            int idBtnRadioSelectionne = radioGroupMonstres.getCheckedRadioButtonId();
            if (idBtnRadioSelectionne == -1) {
                Toast.makeText(Activity2.this, "Veuillez selectionner un monstre", Toast.LENGTH_SHORT).show();
                return;
            }

            String nbMonstresString = txtNbMonstres.getText().toString();
            if (nbMonstresString.isEmpty()) {
                Toast.makeText(Activity2.this, "Veuillez entrer un nombre de monstres valide", Toast.LENGTH_SHORT).show();
                return;
            }
            int nbMonstresInt = Integer.parseInt(nbMonstresString);
            if (nbMonstresInt < 1) {
                Toast.makeText(Activity2.this, "Veuillez entrer un nombre de monstres valide", Toast.LENGTH_SHORT).show();
                return;
            }

            // creer monstres selectionnes
            ArrayList<Monstre> monstres = creerMonstreSelectionne(idBtnRadioSelectionne, nbMonstresInt);
            passerAuFragment2(monstres);
        });
    }

    private ArrayList<Monstre> creerMonstreSelectionne(int idBtnRadio, int nbMonstres) {
        ArrayList<Monstre> monstres = new ArrayList<>();
        String race;
        if (idBtnRadio == R.id.radio_troll) {
            race = "Troll";
        } else if (idBtnRadio == R.id.radio_ogre) {
            race = "Ogre";
        } else {
            race = "Vampire";
        }

        // creation monstres
        for (int i = 0; i < nbMonstres; i++) {
            Monstre.Type type = (i % 2 == 0) ? Monstre.Type.MECHANT : Monstre.Type.GENTIL;
            Monstre monstre = new Monstre(race, type, i + 1);
            monstre.setNom(race + (i + 1));
            monstres.add(monstre);
        }
        return monstres;
    }

    private void passerAuFragment2(ArrayList<Monstre> monstres) {
        Intent intent = new Intent(Activity2.this, Activity3.class);
        Intent intent2 = getIntent();
        String nomChevalier = intent2.getStringExtra("nomChevalier");
        String genreChevalier = intent2.getStringExtra("genreChevalier");

        // passer info activity3
        intent.putExtra("listeDeMonstres", monstres);
        intent.putExtra("nomChevalier", nomChevalier);
        intent.putExtra("genreChevalier", genreChevalier);

        startActivity(intent);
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
