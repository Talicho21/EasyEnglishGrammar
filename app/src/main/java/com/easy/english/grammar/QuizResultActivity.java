package com.easy.english.grammar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class QuizResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz_result);

        TextView tvScore = findViewById(R.id.tv_final_score);
        TextView tvMessage = findViewById(R.id.tv_result_message);
        Button btnRetry = findViewById(R.id.btn_retry);
        Button btnHome = findViewById(R.id.btn_home_result);

        Intent intent = getIntent();
        int score = intent.getIntExtra("SCORE", 0);
        int total = intent.getIntExtra("TOTAL", 0);

        tvScore.setText(score + "/" + total);

        // Calculate percentage
        double percentage = (score * 100.0) / total;

        // Set message based on score
        if (percentage >= 80) {
            tvMessage.setText("Excellent! 🎉\nYou're a grammar star!");
            tvMessage.setTextColor(Color.GREEN);
        } else if (percentage >= 60) {
            tvMessage.setText("Good Job! 👍\nKeep practicing!");
            tvMessage.setTextColor(Color.parseColor("#FF9800"));
        } else {
            tvMessage.setText("Keep Learning! 📚\nReview the lessons and try again!");
            tvMessage.setTextColor(Color.RED);
        }

        btnRetry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(QuizResultActivity.this, QuizActivity.class);
                startActivity(intent);
                finish();
            }
        });

        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(QuizResultActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }
}