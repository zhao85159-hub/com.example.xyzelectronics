package com.example.xyzelectronics;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class SideMenuDialogFragment extends DialogFragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_side_menu, container, false);

    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Dashboard
        View menuDashboard = view.findViewById(R.id.menu_dashboard);
        if (menuDashboard != null) {
            menuDashboard.setOnClickListener(v -> {
                Intent intent = new Intent(getActivity(), DashboardActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT); // optimise
                startActivity(intent);
                dismiss(); //close side menu
            });
        }

        //  Product Inventory
        View menuInventory = view.findViewById(R.id.menu_inventory);
        if (menuInventory != null) {
            menuInventory.setOnClickListener(v -> {
                Intent intent = new Intent(getActivity(), ProductListActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                startActivity(intent);
                dismiss(); //close side menu
            });
        }

        // Log Out
        Button btnLogout = view.findViewById(R.id.btn_logout); // 确保 ID 与 XML 中一致
        if (btnLogout != null) {
            btnLogout.setOnClickListener(v -> {
                //logout -go to login
                Intent intent = new Intent(getActivity(), MainActivity.class);

                // ensures user clicks "Exit", will not return to the main interface
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

                //
                startActivity(intent);

                // 4. close side menu，destroy  MainActivity
                dismiss();
                if (getActivity() != null) {
                    getActivity().finish();
                }
            });
        }

    }
    @Override
    public void onStart() {
        super.onStart();
        //  Set window pops up from the left and takes up 85% of the screen width
        Window window = getDialog().getWindow();
        if (window != null) {
            // Transparent background
            window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

            DisplayMetrics displayMetrics = new DisplayMetrics();
            getActivity().getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);

            WindowManager.LayoutParams params = window.getAttributes();
            params.gravity = Gravity.START; //Display on the left

            // The width = 85 of the screen width
            params.width = (int) (displayMetrics.widthPixels * 0.85);
            params.height = ViewGroup.LayoutParams.MATCH_PARENT;

            window.setAttributes(params);
        }
    }
}