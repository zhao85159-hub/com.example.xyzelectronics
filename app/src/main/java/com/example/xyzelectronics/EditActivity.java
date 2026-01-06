package com.example.xyzelectronics;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditActivity extends AppCompatActivity {

    private EditText etName, etPrice, etStock;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit);

        // 1. id
        etName = findViewById(R.id.et_name);
        etPrice = findViewById(R.id.et_price);
        etStock = findViewById(R.id.et_stock);
        Button btnSave = findViewById(R.id.btn_save);
        Button btnCancel = findViewById(R.id.btn_cancel);

        // 2. get the  Pre-fill Data
        String oldName = getIntent().getStringExtra("PRODUCT_NAME");
        String oldPrice = getIntent().getStringExtra("PRODUCT_PRICE");

        if (oldName != null) {
            etName.setText(oldName);
            etPrice.setText(oldPrice);
            // Suppose the default inventory is 500
            etStock.setText("500");
        }

        // 3. Save button-> Return the modified data
        btnSave.setOnClickListener(v -> {
            String newName = etName.getText().toString();
            String newPrice = etPrice.getText().toString();
            String newStock = etStock.getText().toString();

            // transform data
            Intent resultIntent = new Intent();
            resultIntent.putExtra("NEW_NAME", newName);
            resultIntent.putExtra("NEW_PRICE", newPrice);
            resultIntent.putExtra("NEW_STOCK", newStock);

            // mark sucessful
            setResult(RESULT_OK, resultIntent);

            Toast.makeText(this, "Saved!", Toast.LENGTH_SHORT).show();
            finish();
        });

        // 4. Cancel button
        btnCancel.setOnClickListener(v -> finish());
    }
}