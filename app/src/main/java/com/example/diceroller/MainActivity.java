package com.example.diceroller;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.diceroller.databinding.ActivityMainBinding;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding mainBinding;

    private Random random = new Random();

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

        mainBinding.buttonRoll.setOnClickListener(view -> {
            rollDice();
        });
    }

    void rollDice() {

        int number = random.nextInt(6) + 1;

        switch (number) {
            case 1:
                mainBinding.imageDice.setImageResource(R.drawable.dice_1);
                break;

            case 2:
                mainBinding.imageDice.setImageResource(R.drawable.dice_2);
                break;

            case 3:
                mainBinding.imageDice.setImageResource(R.drawable.dice_3);
                break;

            case 4:
                mainBinding.imageDice.setImageResource(R.drawable.dice_4);
                break;

            case 5:
                mainBinding.imageDice.setImageResource(R.drawable.dice_5);
                break;

            case 6:
                mainBinding.imageDice.setImageResource(R.drawable.dice_6);
                break;
        }
    }
}