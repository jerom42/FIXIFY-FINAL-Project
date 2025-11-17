package com.example.fixify.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fixify.R;
import com.example.fixify.models.JobRequest;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.chip.Chip;

import java.util.List;

public class JobRequestAdapter extends RecyclerView.Adapter<JobRequestAdapter.JobViewHolder> {

    private List<JobRequest> jobs;
    private OnJobClickListener onJobClickListener;
    private OnJobAcceptListener onJobAcceptListener;

    // Listener interfaces
    public interface OnJobClickListener {
        void onJobClick(JobRequest job);
    }

    public interface OnJobAcceptListener {
        void onJobAccept(JobRequest job);
    }

    // Constructor with both listeners
    public JobRequestAdapter(List<JobRequest> jobs,
                             OnJobClickListener clickListener,
                             OnJobAcceptListener acceptListener) {
        this.jobs = jobs;
        this.onJobClickListener = clickListener;
        this.onJobAcceptListener = acceptListener;
    }

    // Constructor with only click listener (backward compatible)
    public JobRequestAdapter(List<JobRequest> jobs, OnJobClickListener clickListener) {
        this.jobs = jobs;
        this.onJobClickListener = clickListener;
        this.onJobAcceptListener = null;
    }

    @NonNull
    @Override
    public JobViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_job_request, parent, false);
        return new JobViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull JobViewHolder holder, int position) {
        JobRequest job = jobs.get(position);

        holder.tvTitle.setText(job.getTitle());
        holder.tvDescription.setText(job.getDescription());

        // Set budget
        if (job.getBudget() != null && !job.getBudget().isEmpty()) {
            holder.tvBudget.setText("💰 " + job.getBudget());
        } else {
            holder.tvBudget.setText("💰 Budget not specified");
        }

        // Set location
        if (job.getLocation() != null && !job.getLocation().isEmpty()) {
            holder.tvLocation.setText("📍 " + job.getLocation());
        } else {
            holder.tvLocation.setText("📍 Location not specified");
        }

        // Set posted time
        if (job.getPostedTime() != null && !job.getPostedTime().isEmpty()) {
            holder.tvPostedTime.setText(job.getPostedTime());
        } else {
            holder.tvPostedTime.setVisibility(View.GONE);
        }

        // Set category - FIXED: Check if view exists and method exists
        if (holder.chipCategory != null) {
            try {
                String category = job.getCategory();
                if (category != null && !category.isEmpty()) {
                    holder.chipCategory.setText(category);
                    holder.chipCategory.setVisibility(View.VISIBLE);
                } else {
                    holder.chipCategory.setVisibility(View.GONE);
                }
            } catch (Exception e) {
                // If getCategory() doesn't exist, hide the chip
                holder.chipCategory.setVisibility(View.GONE);
            }
        }

        // View Details button click
        if (holder.btnViewDetails != null) {
            holder.btnViewDetails.setOnClickListener(v -> {
                if (onJobClickListener != null) {
                    onJobClickListener.onJobClick(job);
                }
            });
        }

        // Accept Job button click
        if (holder.btnAcceptJob != null) {
            holder.btnAcceptJob.setOnClickListener(v -> {
                if (onJobAcceptListener != null) {
                    onJobAcceptListener.onJobAccept(job);
                }
            });
        }

        // Card click (optional - can also trigger view details)
        holder.cardJob.setOnClickListener(v -> {
            if (onJobClickListener != null) {
                onJobClickListener.onJobClick(job);
            }
        });
    }

    @Override
    public int getItemCount() {
        return jobs != null ? jobs.size() : 0;
    }

    static class JobViewHolder extends RecyclerView.ViewHolder {
        MaterialCardView cardJob;
        TextView tvTitle;
        TextView tvDescription;
        TextView tvBudget;
        TextView tvLocation;
        TextView tvPostedTime;
        Chip chipCategory;
        Button btnViewDetails;
        Button btnAcceptJob;

        public JobViewHolder(@NonNull View itemView) {
            super(itemView);
            cardJob = itemView.findViewById(R.id.cardJob);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvBudget = itemView.findViewById(R.id.tvBudget);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            tvPostedTime = itemView.findViewById(R.id.tvPostedTime);
            chipCategory = itemView.findViewById(R.id.chipCategory);
            btnViewDetails = itemView.findViewById(R.id.btnViewDetails);
            btnAcceptJob = itemView.findViewById(R.id.btnAcceptJob);
        }
    }

    // Method to update the list
    public void updateJobs(List<JobRequest> newJobs) {
        this.jobs = newJobs;
        notifyDataSetChanged();
    }
}