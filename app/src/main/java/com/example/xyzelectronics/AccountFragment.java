package com.example.xyzelectronics;
import static android.app.PendingIntent.getActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class AccountFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // 1.Load layout
        View view = inflater.inflate(R.layout.fragment_account, container, false);


        EditText etUser = view.findViewById(R.id.etUsername);
        EditText etPass = view.findViewById(R.id.etPassword);
        Button btnLogin = view.findViewById(R.id.btnLogin);

        // 2. Set click event
        btnLogin.setOnClickListener(v -> {
            String username = etUser.getText().toString();
            String password = etPass.getText().toString();

            if (username.equals("admin") && password.equals("admin")) {

                Toast.makeText(getActivity(), "Login Successful!", Toast.LENGTH_SHORT).show();
//                //3. (getActivity) ->  (ProductListActivity)
                Intent intent = new Intent(getActivity(), ProductListActivity.class);
                startActivity(intent);

            } else {
                Toast.makeText(getActivity(), "Wrong Username or Password!", Toast.LENGTH_SHORT).show();
            }
        });
        return view;
    }
}