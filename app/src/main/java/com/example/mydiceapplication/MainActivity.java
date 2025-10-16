package com.example.mydiceapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Link UI elements
        Button rollBtn = findViewById(R.id.Roll_btn);
        ImageView leftDice = findViewById(R.id.image_leftDice);
        ImageView middleDice = findViewById(R.id.image_middleDice);
        ImageView rightDice = findViewById(R.id.image_rightDice);

        // Array of dice images
        int[] diceArray = {
                R.drawable.dice1,
                R.drawable.dice2,
                R.drawable.dice3,
                R.drawable.dice4,
                R.drawable.dice5,
                R.drawable.dice6
        };

        Random random = new Random();

        rollBtn.setOnClickListener(v -> {
            // Change button color temporarily
            rollBtn.setBackgroundTintList(ContextCompat.getColorStateList(this, android.R.color.holo_blue_dark));

            // Generate random values
            int number1 = random.nextInt(6);
            int number2 = random.nextInt(6);
            int number3 = random.nextInt(6);

            // Set dice images
            leftDice.setImageResource(diceArray[number1]);
            middleDice.setImageResource(diceArray[number2]);
            rightDice.setImageResource(diceArray[number3]);

            // Calculate total
            int total = (number1 + 1) + (number2 + 1) + (number3 + 1);

            // Show total in Toast
            Toast.makeText(MainActivity.this, "You rolled a total of: " + total, Toast.LENGTH_SHORT).show();
            //test
            // Restore button color after delay
            rollBtn.postDelayed(() ->
                    rollBtn.setBackgroundTintList(ContextCompat.getColorStateList(
                            this, android.R.color.holo_purple)), 300);
        });
    }
}