package com.example.courseslist;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.courseslist.databinding.ItemCourseBinding;

import java.util.ArrayList;

public class CourseAdapter extends
        RecyclerView.Adapter<CourseAdapter.ViewHolder> {

    private ArrayList<Course> items;

    public CourseAdapter(ArrayList<Course> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent,
                                         int viewType) {

        ItemCourseBinding binding =
                ItemCourseBinding.inflate(
                        LayoutInflater.from(parent.getContext()),
                        parent,
                        false);

        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder,
                                 int position) {

        Course course = items.get(position);

        holder.binding.imageCourse.setImageResource(
                course.getImage());

        holder.binding.textCourseName.setText(
                course.getName());

        holder.binding.textCourseCount.setText(
                String.valueOf(course.getCount()));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ItemCourseBinding binding;

        public ViewHolder(ItemCourseBinding binding) {
            super(binding.getRoot());

            this.binding = binding;
        }
    }
}