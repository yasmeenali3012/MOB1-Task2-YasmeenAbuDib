package com.example.affirmations;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.affirmations.databinding.ItemAffirmationBinding;

import java.util.ArrayList;

public class AffirmationAdapter extends
        RecyclerView.Adapter<AffirmationAdapter.ViewHolder> {

    private ArrayList<Affirmation> items;

    public AffirmationAdapter(ArrayList<Affirmation> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent,
                                         int viewType) {

        ItemAffirmationBinding binding =
                ItemAffirmationBinding.inflate(
                        LayoutInflater.from(parent.getContext()),
                        parent,
                        false);

        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder,
                                 int position) {

        Affirmation affirmation = items.get(position);

        holder.binding.imageAffirmation.setImageResource(
                affirmation.getImage());

        holder.binding.textAffirmation.setText(
                affirmation.getText());
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ItemAffirmationBinding binding;

        public ViewHolder(ItemAffirmationBinding binding) {
            super(binding.getRoot());

            this.binding = binding;
        }
    }
}