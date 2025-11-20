package com.example.travail_pratique_2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class Activity5 extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_5);

        // ajuster padding systeme
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main5), (vue, insets) -> {
            Insets barresSysteme = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            vue.setPadding(barresSysteme.left, barresSysteme.top, barresSysteme.right, barresSysteme.bottom);
            return insets;
        });

        // recuperer data
        Intent intentRecu = getIntent();
        String nomHero = intentRecu.getStringExtra("heroNom");
        boolean estVictoire = intentRecu.getBooleanExtra("estVictoire", false);
        if (nomHero == null) nomHero = "Heros";

        // afficher fragment fin
        if (savedInstanceState == null) {
            Fragment fragmentFin;
            if (estVictoire) fragmentFin = Fragment1.nouvelleInstance(nomHero);
            else fragmentFin = Fragment2.nouvelleInstance(nomHero, false);

            FragmentManager gestionnaireFragments = getSupportFragmentManager();
            FragmentTransaction transaction = gestionnaireFragments.beginTransaction();
            transaction.replace(R.id.fragmentContainerView, fragmentFin);
            transaction.commit();
        }

        // bouton rejouer
        Button boutonRejouer = findViewById(R.id.btn_rejouer);
        boutonRejouer.setOnClickListener(v -> {
            Intent intentRetour = new Intent(Activity5.this, MainActivity.class);
            intentRetour.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intentRetour);
            finish();
        });
    }
}
