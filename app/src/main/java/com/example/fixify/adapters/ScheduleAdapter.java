package com.example.fixify.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fixify.R;
import com.example.fixify.models.DaySchedule;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class ScheduleAdapter extends RecyclerView.Adapter<ScheduleAdapter.ScheduleViewHolder> {

    private List<DaySchedule> schedules;
    private OnTimeSlotClickListener listener;

    public interface OnTimeSlotClickListener {
        void onTimeSlotClick(DaySchedule.TimeSlot timeSlot);
    }

    public ScheduleAdapter(List<DaySchedule> schedules, OnTimeSlotClickListener listener) {
        this.schedules = schedules;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ScheduleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_schedule_day, parent, false);
        return new ScheduleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ScheduleViewHolder holder, int position) {
        DaySchedule schedule = schedules.get(position);
        holder.bind(schedule, listener);
    }

    @Override
    public int getItemCount() {
        return schedules.size();
    }

    static class ScheduleViewHolder extends RecyclerView.ViewHolder {
        private TextView tvDay;
        private ViewGroup timeSlotContainer;

        public ScheduleViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDay = itemView.findViewById(R.id.tvDay);
            timeSlotContainer = itemView.findViewById(R.id.timeSlotContainer);
        }

        public void bind(DaySchedule schedule, OnTimeSlotClickListener listener) {
            tvDay.setText(schedule.getDay());
            timeSlotContainer.removeAllViews();

            for (DaySchedule.TimeSlot timeSlot : schedule.getTimeSlots()) {
                View slotView = LayoutInflater.from(itemView.getContext())
                        .inflate(R.layout.item_time_slot, timeSlotContainer, false);

                MaterialCardView cardSlot = slotView.findViewById(R.id.cardTimeSlot);
                TextView tvTime = slotView.findViewById(R.id.tvTime);
                TextView tvStatus = slotView.findViewById(R.id.tvStatus);

                tvTime.setText(timeSlot.getTime());

                if (timeSlot.isAvailable()) {
                    // Available slot - Green
                    tvStatus.setText("Available");
                    tvStatus.setTextColor(Color.parseColor("#10B981"));
                    cardSlot.setCardBackgroundColor(Color.parseColor("#F0FDF4"));
                    cardSlot.setStrokeColor(Color.parseColor("#10B981"));
                    cardSlot.setStrokeWidth(4);
                } else {
                    // Unavailable slot - Red
                    if (timeSlot.getTime().equals("Closed")) {
                        tvStatus.setText("Closed");
                    } else {
                        tvStatus.setText("Unavailable");
                    }
                    tvStatus.setTextColor(Color.parseColor("#EF4444"));
                    cardSlot.setCardBackgroundColor(Color.parseColor("#FEF2F2"));
                    cardSlot.setStrokeColor(Color.parseColor("#EF4444"));
                    cardSlot.setStrokeWidth(4);
                }

                cardSlot.setOnClickListener(v -> listener.onTimeSlotClick(timeSlot));
                timeSlotContainer.addView(slotView);
            }
        }
    }
}