package com.siddhant.acadex;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CareerTipsAdapter extends RecyclerView.Adapter<CareerTipsAdapter.TipViewHolder> {

    private Context context;
    private List<CareerTip> tipList;

    public CareerTipsAdapter(Context context, List<CareerTip> tipList) {
        this.context = context;
        this.tipList = tipList;
    }

    @NonNull
    @Override
    public TipViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_career_tip, parent, false);
        return new TipViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TipViewHolder holder, int position) {
        CareerTip tip = tipList.get(position);
        holder.title.setText(tip.getTitle());
        holder.description.setText(tip.getDescription());

        holder.readMore.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(tip.getUrl()));
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return tipList.size();
    }

    public static class TipViewHolder extends RecyclerView.ViewHolder {
        TextView title, description;
        Button readMore;

        public TipViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tipTitle);
            description = itemView.findViewById(R.id.tipDescription);
            readMore = itemView.findViewById(R.id.readMoreButton);
        }
    }
}
