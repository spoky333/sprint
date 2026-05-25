package com.example.sprint2.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.sprint2.R;
import com.example.sprint2.model.UserProfile;
import java.util.List;

public class LeaderboardAdapter extends RecyclerView.Adapter<LeaderboardAdapter.ViewHolder> {
    private List<UserProfile> userList;

    public LeaderboardAdapter(List<UserProfile> userList) {
        this.userList = userList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // This inflates your item_leaderboard.xml
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_leaderboard, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        UserProfile user = userList.get(position);

        // Setting the rank (Position starts at 0, so we add 1)
        holder.tvRank.setText("#" + (position + 1));
        holder.tvEmail.setText(user.email);
        holder.tvLevel.setText("Lvl " + user.level);
    }

    @Override
    public int getItemCount() {
        return userList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvRank, tvEmail, tvLevel;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            // These IDs must match exactly what is in your item_leaderboard.xml
            tvRank = itemView.findViewById(R.id.tvRank);
            tvEmail = itemView.findViewById(R.id.tvUserEmail);
            tvLevel = itemView.findViewById(R.id.tvUserLevel);
        }
    }
}