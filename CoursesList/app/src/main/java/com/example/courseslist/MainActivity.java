package com.example.courseslist;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;

import com.example.courseslist.databinding.ActivityMainBinding;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding mainBinding;

    private ArrayList<Course> items = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        items.add(new Course(R.drawable.architecture,
                "Architecture", 58));

        items.add(new Course(R.drawable.automotive,
                "Automotive", 30));

        items.add(new Course(R.drawable.biology,
                "Biology", 90));

        items.add(new Course(R.drawable.crafts,
                "Crafts", 121));

        items.add(new Course(R.drawable.business,
                "Business", 78));

        items.add(new Course(R.drawable.culinary,
                "Culinary", 118));

        items.add(new Course(R.drawable.design,
                "Design", 423));

        items.add(new Course(R.drawable.ecology,
                "Ecology", 28));

        items.add(new Course(R.drawable.engineering,
                "Engineering", 67));

        items.add(new Course(R.drawable.fashion,
                "Fashion", 92));

        items.add(new Course(R.drawable.finance,
                "Finance", 100));

        items.add(new Course(R.drawable.film,
                "Film", 165));

        items.add(new Course(R.drawable.gaming,
                "Gaming", 37));

        items.add(new Course(R.drawable.geology,
                "Geology", 290));

        mainBinding.recyclerCourses.setLayoutManager(
                new GridLayoutManager(this, 2));

        CourseAdapter adapter = new CourseAdapter(items);

        mainBinding.recyclerCourses.setAdapter(adapter);
    }
}