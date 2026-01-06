package com.example.xyzelectronics;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ManagerFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // 1. load
        View view = inflater.inflate(R.layout.activity_manager_fragment, container, false);

        // Product Inventory
        TextView btnProduct = view.findViewById(R.id.menuProductInventory);

        // 3. setOnClickListener
        if (btnProduct != null) {
            btnProduct.setOnClickListener(v -> {
                // go to ProductListActivity
                Intent intent = new Intent(getActivity(), ProductListActivity.class);
                startActivity(intent);
            });
        }


        return view;
    }
}