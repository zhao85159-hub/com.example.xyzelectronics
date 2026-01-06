package com.example.xyzelectronics;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class ProductListActivity extends AppCompatActivity {

    private LinearLayout productListLayout;

    // 1. receive the return data of newly added products
    private final ActivityResultLauncher<Intent> addLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
        if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
            Intent data = result.getData();
            // add a new card to the top of the list
            addNewProductCard(data.getStringExtra("NEW_NAME"), data.getStringExtra("NEW_PRICE"), data.getStringExtra("NEW_STOCK"));
            Toast.makeText(this, "New Product Added!", Toast.LENGTH_SHORT).show();
        }
    });


    // 2.  receive the return data of old items for editing
    private final ActivityResultLauncher<Intent> editLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
        if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
            Intent data = result.getData();
            int index = data.getIntExtra("EDIT_INDEX", -1);

            // modify the text on the existing card
            if (index != -1) {
                TextView tvBrand = findViewById(getResources().getIdentifier("brand" + index, "id", getPackageName()));
                TextView tvPrice = findViewById(getResources().getIdentifier("price" + index, "id", getPackageName()));
                if (tvBrand != null) tvBrand.setText(data.getStringExtra("NEW_NAME"));
                if (tvPrice != null) tvPrice.setText(data.getStringExtra("NEW_PRICE"));
                Toast.makeText(this, "Changes Saved!", Toast.LENGTH_SHORT).show();
            }
        }
    });

    private void passDataToIntent(View v, Intent intent, int index) {
        // 1. automatically capture text (based on brand1, price1...)
        TextView tvBrand = v.findViewById(getResources().getIdentifier("brand" + index, "id", getPackageName()));
        TextView tvPrice = v.findViewById(getResources().getIdentifier("price" + index, "id", getPackageName()));

        if (tvBrand != null) intent.putExtra("PRODUCT_NAME", tvBrand.getText().toString());
        if (tvPrice != null) intent.putExtra("PRODUCT_PRICE", tvPrice.getText().toString());

        // 2. automatically match suffixes and capture descriptions (例如从 card_iphone 提取出 iphone)
        String entryName = getResources().getResourceEntryName(v.getId());
        String suffix = entryName.replace("card_", "");

        int descId = getResources().getIdentifier("desc_" + suffix, "id", getPackageName());
        TextView tvDesc = v.findViewById(descId);
        if (tvDesc != null) intent.putExtra("PRODUCT_DESC", tvDesc.getText().toString());

        // 3. auto-match images (suffix + _300)
        int imgResId = getResources().getIdentifier(suffix + "_300", "drawable", getPackageName());
        intent.putExtra("PRODUCT_IMAGE", imgResId);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_list);

        // 1.  productListLayout
        productListLayout = findViewById(R.id.layout_product_list);

        // 2.  Add
        LinearLayout navAdd = findViewById(R.id.navAdd);
        if (navAdd != null) {
            navAdd.setOnClickListener(v -> {
                Intent intent = new Intent(ProductListActivity.this, EditActivity.class);
                addLauncher.launch(intent); // 👈 使用新增专用的 Launcher
            });
        }

        //  Account
        View navAccount = findViewById(R.id.navAccount);
        if (navAccount != null) {
            navAccount.setOnClickListener(v -> {
                SideMenuDialogFragment sideMenu = new SideMenuDialogFragment();
                sideMenu.show(getSupportFragmentManager(), "sideMenu");
            });
        }

        LinearLayout navHome = findViewById(R.id.navHome);
        if (navHome != null) {
            navHome.setOnClickListener(v -> {
                // Dashboard
                Intent intent = new Intent(this, DashboardActivity.class);

                //  total number of current products
                if (productListLayout != null) {
                    intent.putExtra("TOTAL_COUNT", productListLayout.getChildCount());
                }

                startActivity(intent);
            });
        }

// detail VS edit
        int[] cardIds = {R.id.card_iphone, R.id.card_laptop, R.id.card_tv, R.id.card_robot, R.id.card_dishwasher, R.id.card_tablet, R.id.card_smartwatch, R.id.card_headphones, R.id.card_speaker, R.id.card_camera};

        for (int i = 0; i < cardIds.length; i++) {
            int id = cardIds[i];
            View card = findViewById(id);
            if (card != null) {
                final int index = i + 1;
                String suffix = getResources().getResourceEntryName(id).replace("card_", "");

                // cardview -> detail
                card.setOnClickListener(v -> {
                    Intent intent = new Intent(ProductListActivity.this, ProductDetailActivity.class);
                    passDataToIntent(v, intent, index); // 打包数据
                    startActivity(intent);
                });

                // editbtn-> edit
                int editBtnId = getResources().getIdentifier("edit_" + suffix, "id", getPackageName());
                View btnEdit = card.findViewById(editBtnId);

                if (btnEdit != null) {
                    btnEdit.setOnClickListener(v -> {
                        Intent intent = new Intent(ProductListActivity.this, EditActivity.class);
                        passDataToIntent(card, intent, index); // data packaging
                        intent.putExtra("EDIT_INDEX", index);  // 记录位置
                        editLauncher.launch(intent);           // 使用编辑专用接收器
                    });
                }
            }
            // 1. click navhome->  Dashboard
            findViewById(R.id.navHome).setOnClickListener(v -> {
                Intent intent = new Intent(this, DashboardActivity.class);
                // + FLAG Prevent the page from opening repeatedly and save memory
                intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                startActivity(intent);
            });

// 2. add
            findViewById(R.id.navAdd).setOnClickListener(v -> {
                Intent intent = new Intent(this, EditActivity.class);
                startActivity(intent);
            });

// 3.myaccount
            findViewById(R.id.navAccount).setOnClickListener(v -> {
                SideMenuDialogFragment sideMenu = new SideMenuDialogFragment();
                sideMenu.show(getSupportFragmentManager(), "sideMenu");
            });
        }
    }
// dynamically adding new cards
        void addNewProductCard (String brand, String price, String stock){
            if (productListLayout == null) return;

            CardView card = new CardView(this);

            // --- add new card，give size
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            params.setMargins(10, 20, 10, 40);
            card.setLayoutParams(params);

            card.setCardBackgroundColor(Color.WHITE);
            card.setRadius(30f);
            card.setCardElevation(10f);

            LinearLayout innerLayout = new LinearLayout(this);
            innerLayout.setOrientation(LinearLayout.VERTICAL);
            innerLayout.setPadding(60, 40, 60, 40);

            TextView tvBrand = new TextView(this);
            tvBrand.setText(brand);
            tvBrand.setTextSize(22f);
            tvBrand.setTextColor(Color.parseColor("#333333"));
            tvBrand.setTypeface(null, android.graphics.Typeface.BOLD);

            TextView tvPrice = new TextView(this);
            tvPrice.setText("$ " + price);
            tvPrice.setTextSize(18f);
            tvPrice.setTextColor(Color.parseColor("#2D60FF"));
            tvPrice.setTypeface(null, android.graphics.Typeface.BOLD);
            tvPrice.setPadding(0, 10, 0, 0);

            TextView tvStock = new TextView(this);
            tvStock.setText("Stock: " + (stock != null ? stock : "0"));
            tvStock.setTextSize(14f);
            tvStock.setTextColor(Color.GRAY);
            tvStock.setPadding(0, 8, 0, 0);

            innerLayout.addView(tvBrand);
            innerLayout.addView(tvPrice);
            innerLayout.addView(tvStock);
            card.addView(innerLayout);

            productListLayout.addView(card, 0);

            // ynamic cards transform
            card.setOnClickListener(v -> {
                Intent intent = new Intent(ProductListActivity.this, ProductDetailActivity.class);
                intent.putExtra("PRODUCT_NAME", brand);
                intent.putExtra("PRODUCT_PRICE", price);
                intent.putExtra("PRODUCT_STOCK", stock);
                startActivity(intent);
            });
        }
    }