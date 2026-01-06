package com.example.xyzelectronics;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class FullScreenImageDialogFragment extends DialogFragment {

    private static final String ARG_IMAGE_ID = "image_id";


    public static FullScreenImageDialogFragment newInstance(int imageResId) {
        FullScreenImageDialogFragment fragment = new FullScreenImageDialogFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_IMAGE_ID, imageResId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // all screen
        setStyle(DialogFragment.STYLE_NORMAL, android.R.style.Theme_Black_NoTitleBar_Fullscreen);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_fullscreen_image, container, false);

        ImageView ivFull = view.findViewById(R.id.iv_full_image);
        ImageButton btnClose = view.findViewById(R.id.btn_close);

        // get image id
        if (getArguments() != null) {
            int imageResId = getArguments().getInt(ARG_IMAGE_ID);
            ivFull.setImageResource(imageResId);
        }

        // Close the pop-up window
        btnClose.setOnClickListener(v -> dismiss());
        // click image -> Also close the pop-up window
        ivFull.setOnClickListener(v -> dismiss());

        return view;
    }
}