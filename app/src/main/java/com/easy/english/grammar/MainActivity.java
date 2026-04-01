package com.easy.english.grammar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize topic cards
        CardView cardPartsOfSpeech = findViewById(R.id.card_parts_of_speech);
        CardView cardTenses = findViewById(R.id.card_tenses);
        CardView cardSentences = findViewById(R.id.card_sentences);
        CardView cardPunctuation = findViewById(R.id.card_punctuation);
        CardView cardCommonMistakes = findViewById(R.id.card_common_mistakes);
        CardView cardQuiz = findViewById(R.id.card_quiz);

        // Set click listeners
        cardPartsOfSpeech.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openContentActivity("Parts of Speech", 0);
            }
        });

        cardTenses.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openContentActivity("Tenses", 1);
            }
        });

        cardSentences.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openContentActivity("Sentences", 2);
            }
        });

        cardPunctuation.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openContentActivity("Punctuation", 3);
            }
        });

        cardCommonMistakes.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openContentActivity("Common Mistakes", 4);
            }
        });

        cardQuiz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, QuizActivity.class);
                startActivity(intent);
            }
        });
    }

    private void openContentActivity(String topic, int topicIndex) {
        Intent intent = new Intent(MainActivity.this, ContentActivity.class);
        intent.putExtra("TOPIC", topic);
        intent.putExtra("TOPIC_INDEX", topicIndex);
        startActivity(intent);
    }
}