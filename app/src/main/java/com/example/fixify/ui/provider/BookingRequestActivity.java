package com.example.fixify.ui.provider;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.fixify.R;

public class BookingRequestActivity extends AppCompatActivity {

    private String providerName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_booking_request);

        // Initialize
        providerName = getIntent().getStringExtra("providerName");
        if (providerName == null) {
            providerName = "Provider";
        }

        TextView tvTitle = findViewById(R.id.tvTitle);
        EditText etDate = findViewById(R.id.etDate);
        EditText etTime = findViewById(R.id.etTime);
        EditText etNotes = findViewById(R.id.etNotes);
        Button btnSendRequest = findViewById(R.id.btnSendRequest);

        tvTitle.setText("Booking Request for " + providerName);

        // Set default date and time
        etDate.setText("October 26, 2024");
        etTime.setText("2:30 PM");


        etDate.setOnClickListener(view -> {

            Toast.makeText(BookingRequestActivity.this, "Date picker would open here", Toast.LENGTH_SHORT).show();
        });


        etTime.setOnClickListener(view -> {

            Toast.makeText(BookingRequestActivity.this, "Time picker would open here", Toast.LENGTH_SHORT).show();
        });

        btnSendRequest.setOnClickListener(view -> {
            String date = etDate.getText().toString().trim();
            String time = etTime.getText().toString().trim();
            String notes = etNotes.getText().toString().trim();

            if (date.isEmpty() || time.isEmpty()) {
                Toast.makeText(BookingRequestActivity.this, "Please select date and time", Toast.LENGTH_SHORT).show();
                return;
            }

            String successMessage = "Booking request sent to " + providerName + "!";
            Toast.makeText(BookingRequestActivity.this, successMessage, Toast.LENGTH_LONG).show();
            finish();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}