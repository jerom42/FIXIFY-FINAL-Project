package com.example.fixify.ui.provider;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fixify.R;
import com.example.fixify.adapters.ScheduleAdapter;
import com.example.fixify.models.DaySchedule;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class SchedulesActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private TextView tvProviderName;
    private RecyclerView rvSchedule;
    private ScheduleAdapter scheduleAdapter;
    private String providerId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_schedules);

        btnBack = findViewById(R.id.btnBack);
        tvProviderName = findViewById(R.id.tvProviderName);
        rvSchedule = findViewById(R.id.rvSchedule);

        // Get provider ID from intent
        providerId = getIntent().getStringExtra("providerId");
        String providerName = getIntent().getStringExtra("providerName");

        if (providerName != null) {
            tvProviderName.setText(providerName + "'s Schedule");
        } else {
            tvProviderName.setText("Provider Schedule");
        }

        // Back button
        btnBack.setOnClickListener(v -> finish());

        // Setup RecyclerView
        setupScheduleRecyclerView();
    }

    private void setupScheduleRecyclerView() {
        List<DaySchedule> schedules = generateDummySchedule();

        scheduleAdapter = new ScheduleAdapter(schedules, timeSlot -> {
            // Handle time slot click
            if (timeSlot.isAvailable()) {
                Toast.makeText(this,
                        "Selected: " + timeSlot.getDay() + " at " + timeSlot.getTime(),
                        Toast.LENGTH_SHORT).show();
                // Here you can navigate to booking page with selected time
            } else {
                Toast.makeText(this,
                        "This time slot is not available",
                        Toast.LENGTH_SHORT).show();
            }
        });

        rvSchedule.setLayoutManager(new LinearLayoutManager(this));
        rvSchedule.setAdapter(scheduleAdapter);
    }

    private List<DaySchedule> generateDummySchedule() {
        List<DaySchedule> schedules = new ArrayList<>();

        // Monday
        DaySchedule monday = new DaySchedule("Monday");
        monday.addTimeSlot("8:00 AM - 10:00 AM", true);
        monday.addTimeSlot("10:00 AM - 12:00 PM", true);
        monday.addTimeSlot("12:00 PM - 2:00 PM", false); // Lunch break
        monday.addTimeSlot("2:00 PM - 4:00 PM", true);
        monday.addTimeSlot("4:00 PM - 6:00 PM", false); // Booked
        schedules.add(monday);

        // Tuesday
        DaySchedule tuesday = new DaySchedule("Tuesday");
        tuesday.addTimeSlot("8:00 AM - 10:00 AM", true);
        tuesday.addTimeSlot("10:00 AM - 12:00 PM", false); // Booked
        tuesday.addTimeSlot("12:00 PM - 2:00 PM", false); // Lunch break
        tuesday.addTimeSlot("2:00 PM - 4:00 PM", true);
        tuesday.addTimeSlot("4:00 PM - 6:00 PM", true);
        schedules.add(tuesday);

        // Wednesday
        DaySchedule wednesday = new DaySchedule("Wednesday");
        wednesday.addTimeSlot("8:00 AM - 10:00 AM", true);
        wednesday.addTimeSlot("10:00 AM - 12:00 PM", true);
        wednesday.addTimeSlot("12:00 PM - 2:00 PM", false); // Lunch break
        wednesday.addTimeSlot("2:00 PM - 4:00 PM", false); // Booked
        wednesday.addTimeSlot("4:00 PM - 6:00 PM", true);
        schedules.add(wednesday);

        // Thursday
        DaySchedule thursday = new DaySchedule("Thursday");
        thursday.addTimeSlot("8:00 AM - 10:00 AM", false); // Booked
        thursday.addTimeSlot("10:00 AM - 12:00 PM", true);
        thursday.addTimeSlot("12:00 PM - 2:00 PM", false); // Lunch break
        thursday.addTimeSlot("2:00 PM - 4:00 PM", true);
        thursday.addTimeSlot("4:00 PM - 6:00 PM", true);
        schedules.add(thursday);

        // Friday
        DaySchedule friday = new DaySchedule("Friday");
        friday.addTimeSlot("8:00 AM - 10:00 AM", true);
        friday.addTimeSlot("10:00 AM - 12:00 PM", true);
        friday.addTimeSlot("12:00 PM - 2:00 PM", false); // Lunch break
        friday.addTimeSlot("2:00 PM - 4:00 PM", true);
        friday.addTimeSlot("4:00 PM - 6:00 PM", false); // Booked
        schedules.add(friday);

        // Saturday (Half day)
        DaySchedule saturday = new DaySchedule("Saturday");
        saturday.addTimeSlot("9:00 AM - 11:00 AM", true);
        saturday.addTimeSlot("11:00 AM - 1:00 PM", true);
        saturday.addTimeSlot("1:00 PM - 3:00 PM", false); // Not available
        schedules.add(saturday);

        // Sunday (Closed)
        DaySchedule sunday = new DaySchedule("Sunday");
        sunday.addTimeSlot("Closed", false);
        schedules.add(sunday);

        return schedules;
    }
}
