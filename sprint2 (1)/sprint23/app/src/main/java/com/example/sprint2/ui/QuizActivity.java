package com.example.sprint2.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.sprint2.R;
import com.google.ai.client.generativeai.GenerativeModel;
import com.google.ai.client.generativeai.java.GenerativeModelFutures;
import com.google.ai.client.generativeai.type.Content;
import com.google.ai.client.generativeai.type.GenerateContentResponse;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;

import org.json.JSONObject;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class QuizActivity extends AppCompatActivity {

    private TextView tvQuestion, tvScore;
    private LinearLayout layoutButtons, layoutInput;
    private Button btnOpt1, btnOpt2, btnOpt3, btnOpt4, btnSubmitText;
    private EditText etUserAnswer;
    private ProgressBar loadingSpinner;

    private String currentCorrectAnswer = "";
    private int currentCorrectIndex = -1;
    private int score = 0;
    private int questionCount = 1;
    private final int MAX_QUESTIONS = 5;
    private String lang, topic;

    private GenerativeModelFutures model;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        GenerativeModel gm = new GenerativeModel("gemini-1.5-flash", "AIzaSyBEkXAyRoPzis2WrpwgaA3diZSc-G2xzAo");
        model = GenerativeModelFutures.from(gm);

        initViews();
        lang = getIntent().getStringExtra("TECH_STACK");
        topic = getIntent().getStringExtra("TOPIC");

        fetchAIQuestion();
    }

    private void initViews() {
        tvQuestion = findViewById(R.id.tvQuestion);
        tvScore = findViewById(R.id.tvScore);
        loadingSpinner = findViewById(R.id.loadingSpinner);
        layoutButtons = findViewById(R.id.layoutButtons);
        layoutInput = findViewById(R.id.layoutInput);
        btnOpt1 = findViewById(R.id.btnOpt1);
        btnOpt2 = findViewById(R.id.btnOpt2);
        btnOpt3 = findViewById(R.id.btnOpt3);
        btnOpt4 = findViewById(R.id.btnOpt4);
        etUserAnswer = findViewById(R.id.etUserAnswer);
        btnSubmitText = findViewById(R.id.btnSubmitText);

        btnOpt1.setOnClickListener(v -> checkAnswer(0));
        btnOpt2.setOnClickListener(v -> checkAnswer(1));
        btnOpt3.setOnClickListener(v -> checkAnswer(2));
        btnOpt4.setOnClickListener(v -> checkAnswer(3));
        btnSubmitText.setOnClickListener(v -> checkTextAnswer());
    }

    private void fetchAIQuestion() {
        if (questionCount > MAX_QUESTIONS) {
            finishQuiz();
            return;
        }

        loadingSpinner.setVisibility(View.VISIBLE);
        tvQuestion.setText("AI is generating question " + questionCount + "...");

        // Updated Prompt for better JSON reliability
        String prompt = "Generate a " + lang + " question about " + topic + ". " +
                "Type: random among MULTIPLE_CHOICE (4 options), BOOLEAN (True/False), SHORT_ANSWER. " +
                "Return ONLY valid JSON. No markdown. No backticks. " +
                "Structure: {\"type\":\"...\", \"question\":\"...\", \"options\":[\"...\"], \"correct_index\":0, \"correct_answer_string\":\"...\"}";

        Content content = new Content.Builder().addText(prompt).build();
        Executor executor = Executors.newSingleThreadExecutor();
        ListenableFuture<GenerateContentResponse> response = model.generateContent(content);

        Futures.addCallback(response, new FutureCallback<GenerateContentResponse>() {
            @Override
            public void onSuccess(GenerateContentResponse result) {
                String cleanText = result.getText().replace("```json", "").replace("```", "").trim();
                runOnUiThread(() -> parseAIResponse(cleanText));
            }

            @Override
            public void onFailure(Throwable t) {
                runOnUiThread(() -> {
                    loadingSpinner.setVisibility(View.GONE);
                    Toast.makeText(QuizActivity.this, "Check Internet/API Key", Toast.LENGTH_LONG).show();
                });
            }
        }, executor);
    }

    private void parseAIResponse(String jsonString) {
        loadingSpinner.setVisibility(View.GONE);
        try {
            JSONObject json = new JSONObject(jsonString);
            String type = json.getString("type");
            tvQuestion.setText(json.getString("question"));

            if (type.contains("MULTIPLE") || type.contains("BOOLEAN")) {
                layoutButtons.setVisibility(View.VISIBLE);
                layoutInput.setVisibility(View.GONE);
                currentCorrectIndex = json.getInt("correct_index");

                btnOpt1.setText(json.getJSONArray("options").getString(0));
                btnOpt2.setText(json.getJSONArray("options").getString(1));

                if (type.contains("BOOLEAN")) {
                    btnOpt3.setVisibility(View.GONE);
                    btnOpt4.setVisibility(View.GONE);
                } else {
                    btnOpt3.setVisibility(View.VISIBLE);
                    btnOpt3.setText(json.getJSONArray("options").getString(2));
                    btnOpt4.setVisibility(View.VISIBLE);
                    btnOpt4.setText(json.getJSONArray("options").getString(3));
                }
            } else {
                layoutButtons.setVisibility(View.GONE);
                layoutInput.setVisibility(View.VISIBLE);
                currentCorrectAnswer = json.getString("correct_answer_string");
            }
        } catch (Exception e) {
            fetchAIQuestion(); // Auto-retry on parse error
        }
    }

    private void checkAnswer(int selected) {
        if (selected == currentCorrectIndex) score += 10;
        nextQuestion();
    }

    private void checkTextAnswer() {
        String input = etUserAnswer.getText().toString().trim();
        if (input.equalsIgnoreCase(currentCorrectAnswer)) score += 10;
        nextQuestion();
    }

    private void nextQuestion() {
        questionCount++;
        tvScore.setText("Score: " + score);
        fetchAIQuestion();
    }

    private void finishQuiz() {
        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra("TOTAL_SCORE", score);
        startActivity(intent);
        finish();
    }
}