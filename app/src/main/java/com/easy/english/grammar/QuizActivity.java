package com.easy.english.grammar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

public class QuizActivity extends AppCompatActivity {

    private TextView tvQuestion, tvQuestionNumber, tvScore, tvFeedback;
    private RadioButton radioOption1, radioOption2, radioOption3, radioOption4;
    private Button btnSubmit, btnNextQuestion;
    private RadioGroup radioGroupOptions;

    private String[] questions;
    private String[][] options;
    private int[] correctAnswers;
    private int currentQuestion = 0;
    private int score = 0;
    private boolean answerSubmitted = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        // Initialize views
        tvQuestion = findViewById(R.id.tv_question);
        tvQuestionNumber = findViewById(R.id.tv_question_number);
        tvScore = findViewById(R.id.tv_score);
        tvFeedback = findViewById(R.id.tv_feedback);
        radioOption1 = findViewById(R.id.radio_option1);
        radioOption2 = findViewById(R.id.radio_option2);
        radioOption3 = findViewById(R.id.radio_option3);
        radioOption4 = findViewById(R.id.radio_option4);
        btnSubmit = findViewById(R.id.btn_submit);
        btnNextQuestion = findViewById(R.id.btn_next_question);
        ImageButton btnQuizBack = findViewById(R.id.btn_quiz_back);
        radioGroupOptions = findViewById(R.id.radio_group_options);

        // Initialize quiz data
        initializeQuizData();

        // Set initial question
        loadQuestion(currentQuestion);

        // Set button listeners
        btnQuizBack.setOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        btnSubmit.setOnClickListener(v -> {
            if (!answerSubmitted) {
                checkAnswer();
            }
        });

        btnNextQuestion.setOnClickListener(v -> {
            if (currentQuestion < questions.length - 1) {
                currentQuestion++;
                loadQuestion(currentQuestion);
                resetOptions();
            } else {
                // Quiz completed
                showQuizResult();
            }
        });

        // Disable next question button initially
        btnNextQuestion.setEnabled(false);
    }

    private void initializeQuizData() {
        questions = new String[]{
                "What is a noun?",
                "Which word is a verb in: 'The cat sleeps peacefully'?",
                "What tense is used in: 'I will go to school tomorrow'?",
                "Which sentence is a question?",
                "What punctuation mark ends a statement?",
                "Which is correct: 'Their happy' or 'They're happy'?",
                "What part of speech is 'quickly' in: 'She runs quickly'?",
                "Which word is an adjective in: 'The big red ball'?"
        };

        options = new String[][]{
                {"A naming word", "An action word", "A describing word", "A joining word"},
                {"The", "cat", "sleeps", "peacefully"},
                {"Present Tense", "Past Tense", "Future Tense", "Present Continuous"},
                {"Go to school.", "What is your name?", "I am happy.", "Close the door."},
                {"Question Mark (?)", "Exclamation Mark (!)", "Period (.)", "Comma (,)"},
                {"Their happy", "They're happy", "There happy", "All are correct"},
                {"Noun", "Verb", "Adverb", "Adjective"},
                {"The", "big", "red", "ball"}
        };

        correctAnswers = new int[]{0, 2, 2, 1, 2, 1, 2, 1}; // Index of correct answers
    }

    private void loadQuestion(int index) {
        tvQuestion.setText(questions[index]);
        tvQuestionNumber.setText(getString(R.string.question_number_of_total, index + 1, questions.length));

        radioOption1.setText(options[index][0]);
        radioOption2.setText(options[index][1]);
        radioOption3.setText(options[index][2]);
        radioOption4.setText(options[index][3]);

        answerSubmitted = false;
        tvFeedback.setVisibility(View.GONE);
        btnSubmit.setEnabled(true);
        btnNextQuestion.setEnabled(false);

        // Update score display
        tvScore.setText(getString(R.string.score_text, score, questions.length));
    }

    private void checkAnswer() {
        int selectedId = radioGroupOptions.getCheckedRadioButtonId();

        if (selectedId == -1) {
            Toast.makeText(this, getString(R.string.select_answer_prompt), Toast.LENGTH_SHORT).show();
            return;
        }

        answerSubmitted = true;
        int selectedAnswer = -1;

        if (selectedId == R.id.radio_option1) selectedAnswer = 0;
        else if (selectedId == R.id.radio_option2) selectedAnswer = 1;
        else if (selectedId == R.id.radio_option3) selectedAnswer = 2;
        else if (selectedId == R.id.radio_option4) selectedAnswer = 3;

        // Highlight correct and incorrect answers
        highlightAnswers(selectedAnswer, correctAnswers[currentQuestion]);

        // Check if answer is correct
        if (selectedAnswer == correctAnswers[currentQuestion]) {
            score++;
            tvFeedback.setText(getString(R.string.correct_feedback));
            tvFeedback.setTextColor(Color.GREEN);
        } else {
            tvFeedback.setText(getString(R.string.incorrect_feedback, options[currentQuestion][correctAnswers[currentQuestion]]));
            tvFeedback.setTextColor(Color.RED);
        }

        tvFeedback.setVisibility(View.VISIBLE);
        tvScore.setText(getString(R.string.score_text, score, questions.length));

        btnSubmit.setEnabled(false);
        btnNextQuestion.setEnabled(true);

        // Update next button text for last question
        if (currentQuestion == questions.length - 1) {
            btnNextQuestion.setText(getString(R.string.see_results));
        }
    }

    private void highlightAnswers(int selected, int correct) {
        // Reset all options first
        resetRadioButtonColor(radioOption1);
        resetRadioButtonColor(radioOption2);
        resetRadioButtonColor(radioOption3);
        resetRadioButtonColor(radioOption4);

        // Highlight correct answer in green
        switch(correct) {
            case 0: radioOption1.setTextColor(Color.GREEN); break;
            case 1: radioOption2.setTextColor(Color.GREEN); break;
            case 2: radioOption3.setTextColor(Color.GREEN); break;
            case 3: radioOption4.setTextColor(Color.GREEN); break;
        }

        // Highlight wrong answer in red (if different from correct)
        if (selected != correct && selected != -1) {
            switch(selected) {
                case 0: radioOption1.setTextColor(Color.RED); break;
                case 1: radioOption2.setTextColor(Color.RED); break;
                case 2: radioOption3.setTextColor(Color.RED); break;
                case 3: radioOption4.setTextColor(Color.RED); break;
            }
        }
    }

    private void resetRadioButtonColor(RadioButton radioButton) {
        radioButton.setTextColor(ContextCompat.getColor(this, R.color.text_primary));
    }

    private void resetOptions() {
        radioGroupOptions.clearCheck();
        resetRadioButtonColor(radioOption1);
        resetRadioButtonColor(radioOption2);
        resetRadioButtonColor(radioOption3);
        resetRadioButtonColor(radioOption4);
    }

    private void showQuizResult() {
        Intent intent = new Intent(QuizActivity.this, QuizResultActivity.class);
        intent.putExtra("SCORE", score);
        intent.putExtra("TOTAL", questions.length);
        startActivity(intent);
        finish();
    }
}
