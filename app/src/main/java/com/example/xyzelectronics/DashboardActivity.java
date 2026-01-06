package com.example.xyzelectronics;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // get the total number of products from the Intent
        int productCount = getIntent().getIntExtra("TOTAL_COUNT", 10);

        // TextView ID，
        TextView tvTotalStock = findViewById(R.id.tv_total_stock);
        if (tvTotalStock != null) {
            tvTotalStock.setText(productCount + " Units");
        }

        // Home Button (Function: Return to/Refresh Dashboard)
        LinearLayout navHome = findViewById(R.id.navHome);
        if (navHome != null) {
            navHome.setOnClickListener(v -> {
                Toast.makeText(this, "Dashboard Refreshed", Toast.LENGTH_SHORT).show();
            });
        }

        // Add id
        LinearLayout navAdd = findViewById(R.id.navAdd);
        if (navAdd != null) {
            navAdd.setOnClickListener(v -> {
                // 参考 Product List 逻辑跳转到 EditActivity
                Intent intent = new Intent(DashboardActivity.this, EditActivity.class);
                startActivity(intent);
            });
        }

        //  Account id-> SideMenuDialogFragment) ---
        View navAccount = findViewById(R.id.navAccount);
        if (navAccount != null) {
            navAccount.setOnClickListener(v -> {
                // pop-up side menu appears
                SideMenuDialogFragment sideMenu = new SideMenuDialogFragment();
                sideMenu.show(getSupportFragmentManager(), "sideMenu");
            });
        }
        // 1. navhome ->  Dashboard
        findViewById(R.id.navHome).setOnClickListener(v -> {
            Intent intent = new Intent(this, DashboardActivity.class);
            // Add a FLAG to prevent the page from opening repeatedly and save memory
            intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
            startActivity(intent);
        });

// 2. product list -> add
        findViewById(R.id.navAdd).setOnClickListener(v -> {
            Intent intent = new Intent(this, EditActivity.class);
            startActivity(intent);
        });

// 3. navAccount ->  SideMenuDialogFragment
        findViewById(R.id.navAccount).setOnClickListener(v -> {
            SideMenuDialogFragment sideMenu = new SideMenuDialogFragment();
            sideMenu.show(getSupportFragmentManager(), "sideMenu");
        });
    }
}