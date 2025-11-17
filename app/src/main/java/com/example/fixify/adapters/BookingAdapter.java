package com.example.fixify.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.fixify.R;
import com.example.fixify.models.Booking;
import com.example.fixify.models.BookingStatus;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.chip.Chip;
import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.BookingViewHolder> {

    private List<Booking> bookings;
    private OnBookingClickListener onBookingClickListener;

    public interface OnBookingClickListener {
        void onBookingClick(Booking booking);
    }

    public BookingAdapter(List<Booking> bookings, OnBookingClickListener onBookingClickListener) {
        this.bookings = bookings;
        this.onBookingClickListener = onBookingClickListener;
    }

    @NonNull
    @Override
    public BookingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_booking, parent, false);
        return new BookingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookingViewHolder holder, int position) {
        Booking booking = bookings.get(position);

        switch (booking.getProviderName()) {
            case "Franz Bin Laden":
                holder.ivProfile.setImageResource(R.drawable.franz);
                break;
            case "Carlo Stalin":
                holder.ivProfile.setImageResource(R.drawable.carlo);
                break;
            case "Robb Amin":
                holder.ivProfile.setImageResource(R.drawable.robb);
                break;
            case "James Jung-il":
                holder.ivProfile.setImageResource(R.drawable.james);
                break;
            case "David Heidler":
                holder.ivProfile.setImageResource(R.drawable.david);
                break;
            case "Jerome Akhundzada":
                holder.ivProfile.setImageResource(R.drawable.jerome);
                break;
            default:
                holder.ivProfile.setImageResource(R.drawable.ic_profile);
        }

        holder.tvProviderName.setText(booking.getProviderName());
        holder.tvService.setText(booking.getService());
        holder.tvDateTime.setText(booking.getDate() + " | " + booking.getTime());
        holder.chipStatus.setText(booking.getStatus().name());

        // for bookings status
        if (booking.getStatus() == BookingStatus.UPCOMING) {
            holder.chipStatus.setChipBackgroundColorResource(android.R.color.holo_orange_light);
        } else if (booking.getStatus() == BookingStatus.COMPLETED) {
            holder.chipStatus.setChipBackgroundColorResource(android.R.color.holo_green_light);
        } else if (booking.getStatus() == BookingStatus.PENDING) {
            holder.chipStatus.setChipBackgroundColorResource(android.R.color.holo_blue_light);
        } else if (booking.getStatus() == BookingStatus.CANCELLED) {
            holder.chipStatus.setChipBackgroundColorResource(android.R.color.holo_red_light);
        }

        holder.cardBooking.setOnClickListener(view -> {
            if (onBookingClickListener != null) {
                onBookingClickListener.onBookingClick(booking);
            }
        });
    }

    @Override
    public int getItemCount() {
        return bookings != null ? bookings.size() : 0;
    }

    public static class BookingViewHolder extends RecyclerView.ViewHolder {
        MaterialCardView cardBooking;
        TextView tvProviderName;
        TextView tvService;
        TextView tvDateTime;
        Chip chipStatus;
        ImageView ivProfile;

        public BookingViewHolder(@NonNull View itemView) {
            super(itemView);
            cardBooking = itemView.findViewById(R.id.cardBooking);
            tvProviderName = itemView.findViewById(R.id.tvProviderName);
            tvService = itemView.findViewById(R.id.tvService);
            tvDateTime = itemView.findViewById(R.id.tvDateTime);
            chipStatus = itemView.findViewById(R.id.chipStatus);
            ivProfile = itemView.findViewById(R.id.ivProfile);
        }
    }

    // Method to update data
    public void updateData(List<Booking> newBookings) {
        this.bookings = newBookings;
        notifyDataSetChanged();
    }
}