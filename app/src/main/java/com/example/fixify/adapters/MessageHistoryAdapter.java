package com.example.fixify.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.fixify.R;
import com.example.fixify.models.MessageThread;
import com.google.android.material.card.MaterialCardView;
import java.util.List;

public class MessageHistoryAdapter extends RecyclerView.Adapter<MessageHistoryAdapter.MessageViewHolder> {

    private List<MessageThread> messageThreads;
    private OnMessageClickListener onMessageClickListener;

    public interface OnMessageClickListener {
        void onMessageClick(MessageThread thread);
    }

    public MessageHistoryAdapter(List<MessageThread> messageThreads, OnMessageClickListener listener) {
        this.messageThreads = messageThreads;
        this.onMessageClickListener = listener;
    }

    @NonNull
    @Override
    public MessageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_message_thread, parent, false);
        return new MessageViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MessageViewHolder holder, int position) {
        MessageThread thread = messageThreads.get(position);

        switch (thread.getProviderId()) {
            case "provider_1":
                holder.ivProfile.setImageResource(R.drawable.franz);
                break;
            case "provider_2":
                holder.ivProfile.setImageResource(R.drawable.carlo);
                break;
            case "provider_3":
                holder.ivProfile.setImageResource(R.drawable.robb);
                break;
            case "provider_4":
                holder.ivProfile.setImageResource(R.drawable.james);
                break;
            case "provider_5":
                holder.ivProfile.setImageResource(R.drawable.david);
                break;
            case "provider_6":
                holder.ivProfile.setImageResource(R.drawable.jerome);
                break;
            default:
                holder.ivProfile.setImageResource(R.drawable.ic_profile);
        }

        holder.tvProviderName.setText(thread.getProviderName());
        holder.tvLastMessage.setText(thread.getLastMessage());
        holder.tvTimestamp.setText(thread.getTimestamp());

        // to show unread indicator
        if (thread.hasUnread()) {
            holder.viewUnreadIndicator.setVisibility(View.VISIBLE);
            holder.tvProviderName.setTypeface(null, android.graphics.Typeface.BOLD);
        } else {
            holder.viewUnreadIndicator.setVisibility(View.GONE);
            holder.tvProviderName.setTypeface(null, android.graphics.Typeface.NORMAL);
        }

        // Click listener
        holder.cardMessage.setOnClickListener(v -> {
            if (onMessageClickListener != null) {
                onMessageClickListener.onMessageClick(thread);
            }
        });
    }

    @Override
    public int getItemCount() {
        return messageThreads != null ? messageThreads.size() : 0;
    }

    public static class MessageViewHolder extends RecyclerView.ViewHolder {
        MaterialCardView cardMessage;
        TextView tvProviderName, tvLastMessage, tvTimestamp;
        View viewUnreadIndicator;
        ImageView ivProfile;

        public MessageViewHolder(@NonNull View itemView) {
            super(itemView);
            cardMessage = itemView.findViewById(R.id.cardMessage);
            tvProviderName = itemView.findViewById(R.id.tvProviderName);
            tvLastMessage = itemView.findViewById(R.id.tvLastMessage);
            tvTimestamp = itemView.findViewById(R.id.tvTimestamp);
            viewUnreadIndicator = itemView.findViewById(R.id.viewUnreadIndicator);
            ivProfile = itemView.findViewById(R.id.ivProfile);
        }
    }
}