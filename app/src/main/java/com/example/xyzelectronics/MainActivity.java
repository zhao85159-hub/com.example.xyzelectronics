package com.example.xyzelectronics;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        String target = getIntent().getStringExtra("targetFragment");
        if ("manager".equals(target)) {
            loadFragment(new ManagerFragment());
        } else {
            loadFragment(new AccountFragment());
        }

        // Bottom bar on the dashboard

        View btnHome = findViewById(R.id.navHome);
        View btnAdd = findViewById(R.id.navAdd);
        View btnAccount = findViewById(R.id.navAccount);

        if (btnHome != null) {
            btnHome.setOnClickListener(v -> Toast.makeText(this, "Home Clicked", Toast.LENGTH_SHORT).show());
        }

        if (btnAdd != null) {
            btnAdd.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, ProductListActivity.class);
                startActivity(intent);
            });
        }

        if (btnAccount != null) {
            btnAccount.setOnClickListener(v -> loadFragment(new ManagerFragment()));
        }
    }

    // Click anywhere to hide the keyboard.
    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        if (ev.getAction() == MotionEvent.ACTION_DOWN) {
            View v = getCurrentFocus();
            if (isShouldHideKeyboard(v, ev)) {
                // get the Input Method Manager
                InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                if (imm != null && v != null) {
                    // hide keyboard
                    imm.hideSoftInputFromWindow(v.getWindowToken(), 0);
                    // Clear focus
                    v.clearFocus();
                }
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    // whether to hide the keyboard
    private boolean isShouldHideKeyboard(View v, MotionEvent event) {
        if (v != null && (v instanceof EditText)) {
            Rect rect = new Rect();
            v.getGlobalVisibleRect(rect);
            //  click not within the edit area, hide it.
            return !rect.contains((int) event.getRawX(), (int) event.getRawY());
        }
        return false;
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}
