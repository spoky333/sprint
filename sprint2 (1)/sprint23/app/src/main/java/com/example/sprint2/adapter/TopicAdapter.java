package com.example.sprint2.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.example.sprint2.databinding.ItemTopicCardBinding;
import com.example.sprint2.model.QuestionsTopic;
import java.util.ArrayList;

public class TopicAdapter extends BaseAdapter {

    private final ArrayList<QuestionsTopic> topics;
    private final LayoutInflater inflater;

    public TopicAdapter(Context context, ArrayList<QuestionsTopic> topics) {
        this.topics = topics;
        this.inflater = LayoutInflater.from(context);
    }

    @Override public int getCount() { return topics.size(); }
    @Override public QuestionsTopic getItem(int position) { return topics.get(position); }
    @Override public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ItemTopicCardBinding binding;

        if (convertView == null) {
            binding = ItemTopicCardBinding.inflate(inflater, parent, false);
            convertView = binding.getRoot();
            convertView.setTag(binding);
        } else {
            binding = (ItemTopicCardBinding) convertView.getTag();
        }

        QuestionsTopic topic = topics.get(position);
        binding.tvTopicName.setText(topic.getTopicName());
        binding.tvDescription.setText(topic.getDescription());
        binding.ivIcon.setImageResource(topic.getIconResId());

        return convertView;
    }

    public void remove(int position) {
        topics.remove(position);
        notifyDataSetChanged();
    }
}