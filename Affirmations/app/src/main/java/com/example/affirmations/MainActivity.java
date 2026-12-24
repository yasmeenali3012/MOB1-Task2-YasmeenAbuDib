package com.example.affirmations;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.affirmations.databinding.ActivityMainBinding;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding mainBinding;

    private ArrayList<Affirmation> items = new ArrayList<>();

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

        items.add(new Affirmation(
                R.drawable.affirmation_1,
                "I am strong."));

        items.add(new Affirmation(
                R.drawable.affirmation_2,
                "I believe in myself."));

        items.add(new Affirmation(
                R.drawable.affirmation_3,
                "Each day is a new opportunity."));

        items.add(new Affirmation(
                R.drawable.affirmation_4,
                "I am capable of achieving my goals."));

        items.add(new Affirmation(
                R.drawable.affirmation_5,
                "I choose to be happy."));

        items.add(new Affirmation(
                R.drawable.affirmation_6,
                "I never give up."));

        mainBinding.recyclerAffirmations.setLayoutManager(
                new LinearLayoutManager(this));

        AffirmationAdapter adapter = new AffirmationAdapter(items);

        mainBinding.recyclerAffirmations.setAdapter(adapter);
    }
}