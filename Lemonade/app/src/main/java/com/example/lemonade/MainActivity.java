package com.example.lemonade;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.lemonade.databinding.ActivityMainBinding;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding mainBinding;

    private Random random = new Random();

    private int step = 1;
    private int squeezeCount = 0;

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

        if (savedInstanceState != null) {
            step = savedInstanceState.getInt("step", 1);
            squeezeCount = savedInstanceState.getInt("squeezeCount", 0);
        }

        updateUI();

        mainBinding.imageLemon.setOnClickListener(view -> {
            nextStep();
        });
    }

    void nextStep() {

        switch (step) {

            case 1:
                step = 2;
                squeezeCount = random.nextInt(3) + 2;
                break;

            case 2:
                squeezeCount--;

                if (squeezeCount == 0) {
                    step = 3;
                }
                break;

            case 3:
                step = 4;
                break;

            case 4:
                step = 1;
                break;
        }

        updateUI();
    }

    void updateUI() {

        switch (step) {

            case 1:
                mainBinding.imageLemon.setImageResource(R.drawable.lemon_tree);
                mainBinding.textLemon.setText("Tap the lemon tree to select a lemon");
                break;

            case 2:
                mainBinding.imageLemon.setImageResource(R.drawable.lemon_squeeze);
                mainBinding.textLemon.setText("Keep tapping the lemon to squeeze it");
                break;

            case 3:
                mainBinding.imageLemon.setImageResource(R.drawable.lemon_drink);
                mainBinding.textLemon.setText("Tap the lemonade to drink it");
                break;

            case 4:
                mainBinding.imageLemon.setImageResource(R.drawable.lemon_restart);
                mainBinding.textLemon.setText("Tap the empty glass to start again");
                break;
        }

        mainBinding.imageLemon.setContentDescription(
                mainBinding.textLemon.getText());
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putInt("step", step);
        outState.putInt("squeezeCount", squeezeCount);
        super.onSaveInstanceState(outState);
    }
}