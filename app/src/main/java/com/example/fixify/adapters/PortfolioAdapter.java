package com.example.fixify.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;
import java.util.List;
import com.example.fixify.R;

public class PortfolioAdapter extends RecyclerView.Adapter<PortfolioAdapter.PortfolioViewHolder> {

    private List<String> portfolioItems;
    private String providerId;

    public PortfolioAdapter(List<String> portfolioItems, String providerId) {
        this.portfolioItems = portfolioItems;
        this.providerId = providerId;
    }

    @NonNull
    @Override
    public PortfolioViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_portfolio, parent, false);
        return new PortfolioViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PortfolioViewHolder holder, int position) {
        String item = portfolioItems.get(position);
        holder.tvTitle.setText(item);
        holder.tvDescription.setVisibility(View.GONE);
    }

    @Override
    public int getItemCount() {
        return portfolioItems != null ? portfolioItems.size() : 0;
    }

    public static class PortfolioViewHolder extends RecyclerView.ViewHolder {
        MaterialCardView cardPortfolio;
        TextView tvTitle, tvDescription;

        public PortfolioViewHolder(@NonNull View itemView) {
            super(itemView);
            cardPortfolio = itemView.findViewById(R.id.cardPortfolio);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDescription = itemView.findViewById(R.id.tvDescription);
        }
    }

    public void updateData(List<String> newPortfolioItems, String newProviderId) {
        this.portfolioItems = newPortfolioItems;
        this.providerId = newProviderId;
        notifyDataSetChanged();
    }
}