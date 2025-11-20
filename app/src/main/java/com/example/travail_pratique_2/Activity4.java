package com.example.travail_pratique_2;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class Activity4 extends AppCompatActivity {

    private final int COULEUR_HERO = Color.parseColor("#008000");
    private final int COULEUR_MONSTRE = Color.parseColor("#FF0000");
    private final int COULEUR_SYSTEME = Color.parseColor("#FFFF00");
    private final int COULEUR_VICTOIRE = Color.parseColor("#008000");
    private final int COULEUR_DEFAITE = Color.parseColor("#FF0000");

    private LinearLayout journalCombat;
    private EditText champTexteMunitions;
    private Button boutonCombat;
    private Button boutonTourMonstre;

    private Heros heros;
    private ArrayList<Monstre> listeMonstres;

    private int numeroBataille = 1;
    private boolean tourDuHeroJoue = false;
    private boolean tourDuMonstreJoue = true;
    private MediaPlayer musiqueDeFond;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_4);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main4), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // musique fond
        musiqueDeFond = MediaPlayer.create(this, R.raw.activitycharles);
        musiqueDeFond.setLooping(true);
        musiqueDeFond.start();

        journalCombat = findViewById(R.id.linearLayout);
        champTexteMunitions = findViewById(R.id.edtTxtMunitions);
        boutonCombat = findViewById(R.id.btn_combat);
        boutonTourMonstre = findViewById(R.id.btnTourMonstre);

        // recuperer data
        if (savedInstanceState != null) {
            heros = (Heros) savedInstanceState.getSerializable("heros");
            listeMonstres = (ArrayList<Monstre>) savedInstanceState.getSerializable("listeMonstres");
            numeroBataille = savedInstanceState.getInt("numeroBataille");
            tourDuHeroJoue = savedInstanceState.getBoolean("tourDuHeroJoue");
            tourDuMonstreJoue = savedInstanceState.getBoolean("tourDuMonstreJoue");
        } else {
            heros = (Heros) getIntent().getSerializableExtra("heros");
            listeMonstres = (ArrayList<Monstre>) getIntent().getSerializableExtra("listeDeMonstres");
        }


        // click tour hero
        boutonCombat.setOnClickListener(view -> {
            if (tourDuHeroJoue || !tourDuMonstreJoue) return;
            String saisie = champTexteMunitions.getText().toString();
            jouerTourHero(saisie.isEmpty() ? 0 : Integer.parseInt(saisie));
        });

        // click tour monstre
        boutonTourMonstre.setOnClickListener(view -> {
            if (!tourDuHeroJoue || tourDuMonstreJoue) return;
            jouerTourMonstre();
        });
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putSerializable("heros", heros);
        outState.putSerializable("listeMonstres", listeMonstres);
        outState.putInt("numeroBataille", numeroBataille);
        outState.putBoolean("tourDuHeroJoue", tourDuHeroJoue);
        outState.putBoolean("tourDuMonstreJoue", tourDuMonstreJoue);
    }

    private void jouerTourHero(int nbMunitions) {
        if (heros.getSante() <= 0 || listeMonstres.isEmpty()) return;
        journalCombat.removeAllViews();

        // titre bataille
        SpannableStringBuilder texteStyleTitre = new SpannableStringBuilder("** BATAILLE " + numeroBataille + " **");
        texteStyleTitre.setSpan(new StyleSpan(Typeface.BOLD), 0, texteStyleTitre.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        texteStyleTitre.setSpan(new ForegroundColorSpan(COULEUR_SYSTEME), 0, texteStyleTitre.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        ajouterLog(texteStyleTitre, 24);

        // stats hero
        SpannableStringBuilder texteStats = new SpannableStringBuilder("Héros ");
        int debutNomHero = texteStats.length();
        texteStats.append(heros.getNom());
        int finNomHero = texteStats.length();
        texteStats.setSpan(new StyleSpan(Typeface.BOLD), debutNomHero, finNomHero, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        texteStats.setSpan(new ForegroundColorSpan(COULEUR_HERO), debutNomHero, finNomHero, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        texteStats.append(" a " + heros.getSante() + " sante et " + heros.getMunitions() + " munitions.");
        ajouterLog(texteStats, 20);

        // verification saisie
        if (nbMunitions < 1 || nbMunitions > 3 || nbMunitions > heros.getMunitions()) {
            SpannableStringBuilder texteErreur = new SpannableStringBuilder(heros.getNom());
            texteErreur.setSpan(new ForegroundColorSpan(COULEUR_HERO), 0, texteErreur.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            texteErreur.append(", entrez un nombre de 1 à 3 pas plus que vos munitions");
            ajouterLog(texteErreur, 20);
            return;
        }

        // attaque hero
        int monstresTues = heros.attaquer(nbMunitions);
        if (monstresTues > 0) {
            monstresTues = Math.min(monstresTues, listeMonstres.size());
            SpannableStringBuilder texteSucces = new SpannableStringBuilder("Attaque reussie " + monstresTues + " monstre(s) elimine(s)");
            texteSucces.setSpan(new ForegroundColorSpan(COULEUR_VICTOIRE), 0, texteSucces.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            ajouterLog(texteSucces, 20);
            for (int i = 0; i < monstresTues; i++) listeMonstres.remove(0);
        } else {
            SpannableStringBuilder texteEchec = new SpannableStringBuilder("Attaque echouee aucun monstre elimine");
            texteEchec.setSpan(new ForegroundColorSpan(COULEUR_DEFAITE), 0, texteEchec.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            ajouterLog(texteEchec, 20);
        }

        tourDuHeroJoue = true;
        tourDuMonstreJoue = false;
        verifierFinDuJeu();
    }

    private void jouerTourMonstre() {
        if (heros.getSante() <= 0 || listeMonstres.isEmpty()) return;

        ajouterLog("- Tour des Monstre(s):", 20);
        ajouterLog("Nombre de monstre(s) restant : " + listeMonstres.size(), 20);
        ajouterLog("", 8);

        for (Monstre attaquant : new ArrayList<>(listeMonstres)) {
            if (heros.getSante() <= 0) break;

            SpannableStringBuilder logActionMonstre = new SpannableStringBuilder(attaquant.getNom());
            logActionMonstre.setSpan(new ForegroundColorSpan(COULEUR_MONSTRE), 0, logActionMonstre.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            logActionMonstre.setSpan(new StyleSpan(Typeface.BOLD), 0, logActionMonstre.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

            if (attaquant.getType() == Monstre.Type.GENTIL || attaquant.getMunitions() <= 0) {
                logActionMonstre.append(" est gentil ou a court de munitions il ne fait rien");
                ajouterLog(logActionMonstre, 20);
            } else {
                heros.setSante(heros.getSante() - 1);
                attaquant.utiliserMunitions(1);
                logActionMonstre.append(" attaque --> Heros blesse");
                ajouterLog(logActionMonstre, 20);
            }
        }

        ajouterLog("", 8);

        SpannableStringBuilder texteStatsHero = new SpannableStringBuilder("Héros " + heros.getNom() + " a maintenant " + heros.getSante() + " sante " + heros.getMunitions() + " munition(s)");
        texteStatsHero.setSpan(new StyleSpan(Typeface.BOLD), 0, texteStatsHero.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        texteStatsHero.setSpan(new ForegroundColorSpan(COULEUR_HERO), 0, texteStatsHero.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        ajouterLog(texteStatsHero, 20);

        tourDuHeroJoue = false;
        tourDuMonstreJoue = true;
        numeroBataille++;
        verifierFinDuJeu();
    }

    private void verifierFinDuJeu() {
        SpannableStringBuilder messageFin = null;

        if (heros.getSante() <= 0) {
            messageFin = new SpannableStringBuilder("DESOLE " + heros.getNom() + " vous avez perdu");
            messageFin.setSpan(new ForegroundColorSpan(COULEUR_DEFAITE), 0, messageFin.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            messageFin.setSpan(new StyleSpan(Typeface.BOLD), 0, messageFin.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            redirigerVersActivity5(false);
        } else if (listeMonstres.isEmpty()) {
            messageFin = new SpannableStringBuilder("BRAVO " + heros.getNom() + " vous avez gagne");
            messageFin.setSpan(new ForegroundColorSpan(COULEUR_VICTOIRE), 0, messageFin.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            messageFin.setSpan(new StyleSpan(Typeface.BOLD), 0, messageFin.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            redirigerVersActivity5(true);
        } else if (heros.getMunitions() <= 0 && tourDuHeroJoue) {
            messageFin = new SpannableStringBuilder("Fin du jeu munitions epuisees");
            messageFin.setSpan(new ForegroundColorSpan(COULEUR_DEFAITE), 0, messageFin.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            messageFin.setSpan(new StyleSpan(Typeface.BOLD), 0, messageFin.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
            redirigerVersActivity5(false);
        }

        if (messageFin != null) {
            ajouterLog(messageFin, 26);
            boutonCombat.setEnabled(false);
            boutonTourMonstre.setEnabled(false);
        }
    }

    private void redirigerVersActivity5(boolean estVictoire) {
        Intent intent = new Intent(Activity4.this, Activity5.class);
        intent.putExtra("heroNom", heros.getNom());
        intent.putExtra("estVictoire", estVictoire);
        startActivity(intent);
        finish();
    }

    private void ajouterLog(CharSequence message, float tailleTexte) {
        TextView logTextView = new TextView(this);
        logTextView.setPadding(16, 8, 16, 8);
        logTextView.setTextSize(tailleTexte);
        logTextView.setBackgroundColor(Color.parseColor("#66000000"));
        logTextView.setText(message);
        journalCombat.addView(logTextView);
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (musiqueDeFond != null && musiqueDeFond.isPlaying()) musiqueDeFond.pause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (musiqueDeFond != null && !musiqueDeFond.isPlaying()) musiqueDeFond.start();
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
