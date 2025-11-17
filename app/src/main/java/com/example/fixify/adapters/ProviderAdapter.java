package com.example.fixify.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fixify.R;
import com.example.fixify.models.User;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

import java.util.List;

public class ProviderAdapter extends RecyclerView.Adapter<ProviderAdapter.ProviderViewHolder> {

    private List<User> providers;
    private OnProviderClickListener onProviderClickListener;

    public interface OnProviderClickListener {
        void onProviderClick(User provider);
    }

    public ProviderAdapter(List<User> providers, OnProviderClickListener onProviderClickListener) {
        this.providers = providers;
        this.onProviderClickListener = onProviderClickListener;
    }

    @NonNull
    @Override
    public ProviderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_provider, parent, false);
        return new ProviderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProviderViewHolder holder, int position) {
        User provider = providers.get(position);

        // SET DIFFERENT IMAGES FOR EACH PROFILE
        String providerId = provider.getUserId();
        if (providerId != null) {
            switch (providerId) {
                case "provider_1": // Franz Bin Laden - Plumbing
                    holder.ivProfile.setImageResource(R.drawable.franz);
                    break;
                case "provider_2": // Carlo Stalin - Electrical
                    holder.ivProfile.setImageResource(R.drawable.carlo);
                    break;
                case "provider_3": // Robb Amin - Aircon
                    holder.ivProfile.setImageResource(R.drawable.robb);
                    break;
                case "provider_4": // James Jung-il - Dance
                    holder.ivProfile.setImageResource(R.drawable.james);
                    break;
                case "provider_5": // David Heidler - Carpentry
                    holder.ivProfile.setImageResource(R.drawable.david);
                    break;
                case "provider_6": // Jerome Akhundzada - Painting
                    holder.ivProfile.setImageResource(R.drawable.jerome);
                    break;
                default:
                    holder.ivProfile.setImageResource(R.drawable.ic_profile);
            }
        }

        String fullName = (provider.getFirstName() != null ? provider.getFirstName() : "") +
                " " + (provider.getLastName() != null ? provider.getLastName() : "");

        holder.tvName.setText(fullName.trim().isEmpty() ? "Unknown Provider" : fullName.trim());


        List<String> providerServices = provider.getServices();
        if (providerServices != null && !providerServices.isEmpty()) {
            // Show the first service as the main service
            holder.tvService.setText(providerServices.get(0));
        } else {
            holder.tvService.setText("General Services");
        }

        holder.tvRating.setText("⭐ 4.5");
        holder.tvLocation.setText(provider.getLocation() != null ? provider.getLocation() : "No location");


        holder.chipGroupServices.removeAllViews();
        if (providerServices != null) {
            for (String service : providerServices) {
                Chip chip = new Chip(holder.itemView.getContext());
                chip.setText(service);
                chip.setClickable(false);
                chip.setChipBackgroundColorResource(android.R.color.holo_blue_light);
                chip.setTextColor(holder.itemView.getContext().getResources().getColor(android.R.color.white));
                holder.chipGroupServices.addView(chip);
            }
        }

        holder.cardProvider.setOnClickListener(v -> {
            if (onProviderClickListener != null) {
                onProviderClickListener.onProviderClick(provider);
            }
        });
    }

    @Override
    public int getItemCount() {
        return providers != null ? providers.size() : 0;
    }

    public static class ProviderViewHolder extends RecyclerView.ViewHolder {
        MaterialCardView cardProvider;
        TextView tvName, tvService, tvRating, tvLocation;
        ChipGroup chipGroupServices;
        ImageView ivProfile;

        public ProviderViewHolder(@NonNull View itemView) {
            super(itemView);
            cardProvider = itemView.findViewById(R.id.cardProvider);
            tvName = itemView.findViewById(R.id.tvName);
            tvService = itemView.findViewById(R.id.tvService);
            tvRating = itemView.findViewById(R.id.tvRating);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            chipGroupServices = itemView.findViewById(R.id.chipGroupServices);
            ivProfile = itemView.findViewById(R.id.ivProfile);
        }
    }


    public void updateData(List<User> newProviders) {
        this.providers = newProviders;
        notifyDataSetChanged();
    }
}