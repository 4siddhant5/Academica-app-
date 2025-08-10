package com.siddhant.acadex;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;

public class TimetableAdapter extends RecyclerView.Adapter<TimetableAdapter.ViewHolder> {

    private Context context;
    private List<TimetableEntry> entries;

    public TimetableAdapter(Context context, List<TimetableEntry> entries) {
        this.context = context;
        this.entries = entries;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(context).inflate(R.layout.item_timetable_entry, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        TimetableEntry entry = entries.get(position);

        holder.subject.setText(entry.getSubject());
        holder.dayTime.setText(entry.getDay() + " • " + entry.getStartTime() + " - " + entry.getEndTime());

        holder.itemView.setOnLongClickListener(v -> {
            String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();

            FirebaseFirestore.getInstance()
                    .collection("users")
                    .document(uid)
                    .collection("timetable")
                    .document(entry.getId())
                    .delete()
                    .addOnSuccessListener(unused -> {
                        entries.remove(position);
                        notifyItemRemoved(position);
                        Toast.makeText(context, "Entry deleted", Toast.LENGTH_SHORT).show();
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(context, "Failed to delete", Toast.LENGTH_SHORT).show();
                    });

            return true;
        });
    }

    @Override
    public int getItemCount() {
        return entries.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView subject, dayTime;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            subject = itemView.findViewById(R.id.timetableSubject);
            dayTime = itemView.findViewById(R.id.timetableDayTime);
        }
    }
}
