package com.example.myapplication;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PlatformAdapter extends RecyclerView.Adapter<PlatformAdapter.PlatformViewHolder> {

    private final AsyncListDiffer<Platform> differ = new AsyncListDiffer<>(this, new DiffUtil.ItemCallback<Platform>() {
        @Override
        public boolean areItemsTheSame(@NonNull Platform oldItem, @NonNull Platform newItem) {
            return oldItem.getId().equals(newItem.getId());
        }

        @Override
        public boolean areContentsTheSame(@NonNull Platform oldItem, @NonNull Platform newItem) {
            return oldItem.equals(newItem);
        }
    });

    public void submitList(List<Platform> platforms) {
        differ.submitList(platforms);
    }

    @NonNull
    @Override
    public PlatformViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_platform, parent, false);
        return new PlatformViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlatformViewHolder holder, int position) {
        Platform platform = differ.getCurrentList().get(position);
        holder.bind(platform);
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), Pantalla5Activity.class);
            intent.putExtra("platform", platform.getName());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return differ.getCurrentList().size();
    }

    static class PlatformViewHolder extends RecyclerView.ViewHolder {

        private final ImageView logoImageView;
        private final TextView nameTextView;

        public PlatformViewHolder(@NonNull View itemView) {
            super(itemView);
            logoImageView = itemView.findViewById(R.id.imageView_platform_logo);
            nameTextView = itemView.findViewById(R.id.textView_platform_name);
        }

        public void bind(Platform platform) {
            logoImageView.setImageResource(platform.getLogoResId());
            nameTextView.setText(platform.getName());
        }
    }
}
