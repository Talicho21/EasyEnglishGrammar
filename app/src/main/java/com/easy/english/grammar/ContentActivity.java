package com.easy.english.grammar;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;

public class ContentActivity extends AppCompatActivity {

    private TextView tvTitle, tvContent, tvExamples, tvTip;
    private Button btnPrev, btnNext;
    private ImageButton btnBack, btnHome;

    private int currentTopicIndex = 0;
    private String[] topics = {
            "Parts of Speech",
            "Tenses",
            "Sentences",
            "Punctuation",
            "Common Mistakes"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_content);

        // Initialize views
        tvTitle = findViewById(R.id.tv_title);
        tvContent = findViewById(R.id.tv_content);
        tvExamples = findViewById(R.id.tv_examples);
        tvTip = findViewById(R.id.tv_tip);
        btnPrev = findViewById(R.id.btn_prev);
        btnNext = findViewById(R.id.btn_next);
        btnBack = findViewById(R.id.btn_back);
        btnHome = findViewById(R.id.btn_home);

        // Get topic from intent
        Intent intent = getIntent();
        if (intent != null) {
            String topic = intent.getStringExtra("TOPIC");
            currentTopicIndex = intent.getIntExtra("TOPIC_INDEX", 0);
            if (topic != null) {
                tvTitle.setText(topic);
                loadTopicContent(currentTopicIndex);
            }
        }

        // Set button listeners
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent homeIntent = new Intent(ContentActivity.this, MainActivity.class);
                startActivity(homeIntent);
                finish();
            }
        });

        btnPrev.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentTopicIndex > 0) {
                    currentTopicIndex--;
                    loadTopicContent(currentTopicIndex);
                    updateNavigationButtons();
                }
            }
        });

        btnNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (currentTopicIndex < topics.length - 1) {
                    currentTopicIndex++;
                    loadTopicContent(currentTopicIndex);
                    updateNavigationButtons();
                }
            }
        });

        // Update navigation buttons initially
        updateNavigationButtons();
    }

    private void loadTopicContent(int index) {
        tvTitle.setText(topics[index]);

        switch(index) {
            case 0: // Parts of Speech
                tvContent.setText(getString(R.string.parts_of_speech_content));
                tvExamples.setText(getString(R.string.parts_of_speech_examples));
                tvTip.setText(getString(R.string.parts_of_speech_tip));
                break;

            case 1: // Tenses
                tvContent.setText(getString(R.string.tenses_content));
                tvExamples.setText(getString(R.string.tenses_examples));
                tvTip.setText(getString(R.string.tenses_tip));
                break;

            case 2: // Sentences
                tvContent.setText(getString(R.string.sentences_content));
                tvExamples.setText(getString(R.string.sentences_examples));
                tvTip.setText(getString(R.string.sentences_tip));
                break;

            case 3: // Punctuation
                tvContent.setText(getString(R.string.punctuation_content));
                tvExamples.setText(getString(R.string.punctuation_examples));
                tvTip.setText(getString(R.string.punctuation_tip));
                break;

            case 4: // Common Mistakes
                tvContent.setText(getString(R.string.common_mistakes_content));
                tvExamples.setText(getString(R.string.common_mistakes_examples));
                tvTip.setText(getString(R.string.common_mistakes_tip));
                break;
        }
    }

    private void updateNavigationButtons() {
        btnPrev.setEnabled(currentTopicIndex > 0);
        btnNext.setEnabled(currentTopicIndex < topics.length - 1);

        if (currentTopicIndex == topics.length - 1) {
            btnNext.setText("Finish");
        } else {
            btnNext.setText("Next");
        }
    }
}