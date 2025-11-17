package com.example.fixify.adapters;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.fixify.models.Review;
import java.util.List;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.fixify.R;

public class ReviewAdapter extends RecyclerView.Adapter<ReviewAdapter.ReviewViewHolder> {

    private List<Review> reviews;

    public ReviewAdapter(List<Review> reviews) {
        this.reviews = reviews;
    }

    @NonNull
    @Override
    public ReviewViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_review, parent, false);
        return new ReviewViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReviewViewHolder holder, int position) {
        Review review = reviews.get(position);

        switch (position) {
            case 0:
                holder.ivProfile.setImageResource(R.drawable.franz);
                break;
            case 1:
                holder.ivProfile.setImageResource(R.drawable.carlo);
                break;
            case 2:
                holder.ivProfile.setImageResource(R.drawable.robb);
                break;
            case 3:
                holder.ivProfile.setImageResource(R.drawable.james);
                break;
            case 4:
                holder.ivProfile.setImageResource(R.drawable.david);
                break;
            case 5:
                holder.ivProfile.setImageResource(R.drawable.jerome);
                break;
            default:
                holder.ivProfile.setImageResource(R.drawable.ic_profile);
        }



        holder.tvClientName.setText(review.getClientName());
        holder.ratingBar.setRating(review.getRating());
        holder.tvComment.setText(review.getComment());
        holder.tvDate.setText(review.getDate());

    }

    @Override
    public int getItemCount() {
        return reviews.size();
    }

    public static class ReviewViewHolder extends RecyclerView.ViewHolder {
        TextView tvClientName;
        RatingBar ratingBar;
        TextView tvComment;
        TextView tvDate;
        ImageView ivProfile;

        public ReviewViewHolder(@NonNull View itemView) {
            super(itemView);
            tvClientName = itemView.findViewById(R.id.tvClientName);
            ratingBar = itemView.findViewById(R.id.ratingBar);
            tvComment = itemView.findViewById(R.id.tvComment);
            tvDate = itemView.findViewById(R.id.tvDate);
            ivProfile = itemView.findViewById(R.id.ivProfile);
        }
    }

    // Method to update data
    public void updateData(List<Review> newReviews) {
        this.reviews = newReviews;
        notifyDataSetChanged();
    }
}