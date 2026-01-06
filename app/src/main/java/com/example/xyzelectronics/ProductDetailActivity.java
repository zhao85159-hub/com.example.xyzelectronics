package com.example.xyzelectronics;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class ProductDetailActivity extends AppCompatActivity {

    // define
    private TextView tvName;
    private TextView tvPrice;
    private TextView tvStock;

    // record current data
    private String currentName;
    private String currentPrice;
    private String currentStock;

    // edit
    private final ActivityResultLauncher<Intent> editPageLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    Intent data = result.getData();

                    // 1. get new data
                    String newName = data.getStringExtra("NEW_NAME");
                    String newPrice = data.getStringExtra("NEW_PRICE");
                    String newStock = data.getStringExtra("NEW_STOCK");

                    // 2. UI Update
                    if (tvName != null) tvName.setText(newName);
                    if (tvPrice != null) tvPrice.setText(newPrice);

                    // refresh stock
                    if (tvStock != null && newStock != null) {
                        tvStock.setText("Stock: " + newStock);
                    }

                    // 3. update
                    currentName = newName;
                    currentPrice = newPrice;
                    currentStock = newStock;
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_detail);

        // --- 1. get original data---
        currentName = getIntent().getStringExtra("PRODUCT_NAME");
        currentPrice = getIntent().getStringExtra("PRODUCT_PRICE");
        String desc = getIntent().getStringExtra("PRODUCT_DESC");
        int imageResId = getIntent().getIntExtra("PRODUCT_IMAGE", 0);

        // default 500
        currentStock = "500";

        // --- 2. find id ---
        tvName = findViewById(R.id.tv_detail_name);
        tvPrice = findViewById(R.id.tv_detail_price);
        tvStock = findViewById(R.id.tv_detail_stock);
        TextView tvDesc = findViewById(R.id.tv_detail_desc);
        ImageView ivImage = findViewById(R.id.iv_detail_image);
        ImageButton btnBack = findViewById(R.id.btn_back);
        ImageButton btnEdit = findViewById(R.id.btn_edit);

        // --- 3. display ---
        if (tvName != null) tvName.setText(currentName);
        if (tvPrice != null) tvPrice.setText(currentPrice);
        if (tvStock != null) tvStock.setText("Stock: " + currentStock);
        if (tvDesc != null) tvDesc.setText(desc);
        if (ivImage != null && imageResId != 0) {
            ivImage.setImageResource(imageResId);
        }




        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // edit
        if (btnEdit != null) {
            btnEdit.setOnClickListener(v -> {
                Intent intent = new Intent(ProductDetailActivity.this, EditActivity.class);
                // transfore new  Brand, Price, Stock 都传过去
                intent.putExtra("PRODUCT_NAME", currentName);
                intent.putExtra("PRODUCT_PRICE", currentPrice);
                intent.putExtra("PRODUCT_STOCK", currentStock);

                //  launcher
                editPageLauncher.launch(intent);
            });
        }

        // Click on the picture to enlarge
        if (ivImage != null && imageResId != 0) {
            ivImage.setOnClickListener(v -> {
                FullScreenImageDialogFragment dialog = FullScreenImageDialogFragment.newInstance(imageResId);
                dialog.show(getSupportFragmentManager(), "FullScreenImage");
            });
        }
    }

}