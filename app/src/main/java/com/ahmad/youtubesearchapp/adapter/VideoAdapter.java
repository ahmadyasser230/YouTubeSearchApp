package com.ahmad.youtubesearchapp.adapter;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.ahmad.youtubesearchapp.R;
import com.ahmad.youtubesearchapp.model.VideoItem;
import java.util.List;

public class VideoAdapter extends RecyclerView.Adapter<VideoAdapter.VideoViewHolder> {

    private Context context;
    private List<VideoItem> videoList;

    public VideoAdapter(Context context, List<VideoItem> videoList) {
        this.context = context;
        this.videoList = videoList;
    }

    @NonNull
    @Override
    public VideoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_video, parent, false);
        return new VideoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VideoViewHolder holder, int position) {
        VideoItem videoItem = videoList.get(position);

        holder.textViewTitle.setText(videoItem.getTitle());
        holder.textViewChannel.setText(videoItem.getChannelTitle());
        holder.textViewTime.setText(videoItem.getPublishedAt().replace("T", " ").replace("Z", ""));

        // تحميل الصورة المصغرة باستخدام Glide
        Glide.with(context)
                .load(videoItem.getThumbnailUrl())
                .placeholder(R.drawable.ic_placeholder)
                .into(holder.imageViewThumbnail);

        // فتح الفيديو على YouTube عند النقر
        holder.itemView.setOnClickListener(v -> {
            String videoUrl = "https://www.youtube.com/watch?v=" + videoItem.getVideoId();
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(videoUrl));
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return videoList != null ? videoList.size() : 0;
    }

    // ViewHolder
    static class VideoViewHolder extends RecyclerView.ViewHolder {
        ImageView imageViewThumbnail;
        TextView textViewTitle;
        TextView textViewChannel;
        TextView textViewTime;

        public VideoViewHolder(@NonNull View itemView) {
            super(itemView);
            imageViewThumbnail = itemView.findViewById(R.id.imageViewThumbnail);
            textViewTitle = itemView.findViewById(R.id.textViewTitle);
            textViewChannel = itemView.findViewById(R.id.textViewChannel);
            textViewTime = itemView.findViewById(R.id.textViewTime);
        }
    }
}