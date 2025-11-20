package com.example.travail_pratique_2;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.media3.common.MediaItem;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.ui.PlayerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

public class Fragment2 extends Fragment {

    private static final String ARG_NOM_HERO = "nom_hero";
    private static final String ARG_EST_VICTOIRE = "est_victoire";

    private PlayerView vueLecteur;
    private ExoPlayer exoLecteur;
    private TextView vueTexte;

    public Fragment2() {}

    // creer instance avec nom hero et victoire
    public static Fragment2 nouvelleInstance(String nomHero, boolean estVictoire) {
        Fragment2 fragment = new Fragment2();
        Bundle args = new Bundle();
        args.putString(ARG_NOM_HERO, nomHero);
        args.putBoolean(ARG_EST_VICTOIRE, estVictoire);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_2, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View vue, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(vue, savedInstanceState);

        vueLecteur = vue.findViewById(R.id.playerView_defaite);
        vueTexte = vue.findViewById(R.id.textView_defaite);

        if (getArguments() != null) {
            String nomHero = getArguments().getString(ARG_NOM_HERO);
            boolean estVictoire = getArguments().getBoolean(ARG_EST_VICTOIRE);
            vueTexte.setText(estVictoire ? nomHero + " a gagne !" : nomHero + " a perdu ...");
        }

        initialiserLecteur();
    }

    private void initialiserLecteur() {
        if (exoLecteur == null) {
            exoLecteur = new ExoPlayer.Builder(requireContext()).build();
            vueLecteur.setPlayer(exoLecteur);

            String urlVideo = getString(R.string.video_url_defaite);
            MediaItem elementMedia = MediaItem.fromUri(Uri.parse(urlVideo));
            exoLecteur.setMediaItem(elementMedia);

            exoLecteur.setPlayWhenReady(true);
            exoLecteur.prepare();

            exoLecteur.addListener(new ExoPlayer.Listener() {
                @Override
                public void onPlayerError(PlaybackException erreur) {
                    Toast.makeText(getContext(), "Erreur lecture : " + erreur.getMessage(), Toast.LENGTH_SHORT).show();
                }
            });
        }
    }

    @Override
    public void onStart() {
        super.onStart();
        if (exoLecteur == null) initialiserLecteur();
    }

    @Override
    public void onResume() {
        super.onResume();
        if (exoLecteur != null) exoLecteur.setPlayWhenReady(true);
    }

    @Override
    public void onPause() {
        super.onPause();
        if (exoLecteur != null) exoLecteur.setPlayWhenReady(false);
    }

    @Override
    public void onStop() {
        super.onStop();
        libererLecteur();
    }

    private void libererLecteur() {
        if (exoLecteur != null) {
            exoLecteur.release();
            exoLecteur = null;
        }
    }
}
