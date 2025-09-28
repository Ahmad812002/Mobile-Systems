package com.example.fithaven;

import static android.widget.Toast.LENGTH_SHORT;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;
import android.webkit.WebView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class WorkoutDetailActivity extends AppCompatActivity {

    TextView nameTextView, instructionsTextView, timerTextView;
    CountDownTimer countDownTime;
    private long timeLeftInMillis;
    VideoView videoView;
    WebView youtubeWebView;
    Button backButton;
    Button Start;

    private Boolean isON;

    private FirebaseAuth Auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_workout_detail);

        nameTextView = findViewById(R.id.nameTextView);
        instructionsTextView = findViewById(R.id.instructionsTextView);
        timerTextView = findViewById(R.id.timerTextView);
        backButton = findViewById(R.id.backButton);
        Start = findViewById(R.id.StartTimer);
        Auth = FirebaseAuth.getInstance();
        isON = false;

        Intent intent = getIntent();
        String name = intent.getStringExtra("name");
        String instructions = intent.getStringExtra("instructions");
        int duration = intent.getIntExtra("duration", 30);

        nameTextView.setText(name);
        instructionsTextView.setText(instructions);
        
        timerTextView.setText(formatTime(duration));



            Start.setOnClickListener(v -> {
                if(isON==false) {
                    isON=true;
                    Start.setText("Stop Timer");
                    startTimer(duration);
                    saveWorkoutToUserHistory(name);
                }

                else {
                    isON=false;
                    Start.setText("Start Timer");
                    stopTimer();
                }

            });






        backButton.setOnClickListener(v -> finish());
    }

    private void startTimer(int seconds) {

        countDownTime = new CountDownTimer(seconds * 1000L, 1000) {
            public void onTick(long millisUntilFinished) {
                timeLeftInMillis = millisUntilFinished;
                int sec = (int) (millisUntilFinished / 1000);
                timerTextView.setText(formatTime(sec));
            }

            @Override
            public void onFinish() {
                timeLeftInMillis = 0;
                timerTextView.setText("Done!");
            }
        }.start();
    }

    private void stopTimer() {
        if (countDownTime != null) {
            countDownTime.cancel();
            int secondsLeft = (int) (timeLeftInMillis / 1000);
            timerTextView.setText(formatTime(secondsLeft));
        }
    }


    private String formatTime(int totalSeconds) {
        return String.format(Locale.getDefault(), "%02d:%02d", totalSeconds / 60, totalSeconds % 60);
    }

    private void saveWorkoutToUserHistory(String name) {
        String userID = Auth.getCurrentUser().getUid();
        FirebaseFirestore db = FirebaseFirestore.getInstance();

        Map<String, Object> workout = new HashMap<>();

        workout.put("name", name);

        db.collection("Users")
                .document(userID)
                .update("history", FieldValue.arrayUnion(workout))
                .addOnSuccessListener(unused -> {

                    Toast.makeText(this, "you can always view your history in the history activity", LENGTH_SHORT).show();

                })
                .addOnFailureListener(e -> {

                });
    }
}
