package com.example.fixify.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.fixify.R;

public class RoleSelectionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_role_selection);

        // Button click listeners
        Button btnNeedService = findViewById(R.id.btnNeedService);
        Button btnOfferService = findViewById(R.id.btnOfferService);

        btnNeedService.setOnClickListener(view -> {
            Intent intent = new Intent(this, LoginActivity.class);
            intent.putExtra("role", "client");
            startActivity(intent);
        });

        btnOfferService.setOnClickListener(view -> {
            Intent intent = new Intent(this, LoginActivity.class);
            intent.putExtra("role", "provider");
            startActivity(intent);
        });
    }
}