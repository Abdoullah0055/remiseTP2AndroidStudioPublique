package com.example.travail_pratique_2;

import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.VideoView;
import android.widget.MediaController;

public class Fragment1 extends Fragment {
    private VideoView vueVideo;
    private TextView vueTexte;
    private static final String ARG_NOM_HEROS = "nomHeros";

    public Fragment1() {}

    // creer instance avec nom heros
    public static Fragment1 nouvelleInstance(String nomHeros) {
        Fragment1 fragment = new Fragment1();
        Bundle args = new Bundle();
        args.putString(ARG_NOM_HEROS, nomHeros);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_1, container, false);
    }

    @Override
    public void onViewCreated(View vue, Bundle savedInstanceState) {
        super.onViewCreated(vue, savedInstanceState);

        vueVideo = vue.findViewById(R.id.videoView);
        vueTexte = vue.findViewById(R.id.textView);

        // afficher nom heros
        if (getArguments() != null) {
            String nomHeros = getArguments().getString(ARG_NOM_HEROS);
            if (nomHeros != null) vueTexte.setText("Bravo " + nomHeros + " a gagne !");
        }

        // config video
        String nomPaquet = requireContext().getPackageName();
        Uri uri = Uri.parse("android.resource://" + nomPaquet + "/" + R.raw.victory_royal);
        vueVideo.setVideoURI(uri);

        MediaController controleurMedia = new MediaController(requireContext());
        controleurMedia.setAnchorView(vueVideo);
        vueVideo.setMediaController(controleurMedia);

        vueVideo.setOnPreparedListener(lm -> {
            lm.setLooping(true);
            vueVideo.start();
        });
    }

    @Override
    public void onPause() {
        super.onPause();
        if (vueVideo != null && vueVideo.isPlaying()) vueVideo.pause();
    }

    @Override
    public void onResume() {
        super.onResume();
        if (vueVideo != null && !vueVideo.isPlaying()) vueVideo.start();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (vueVideo != null) {
            vueVideo.stopPlayback();
            vueVideo = null;
        }
    }
}
