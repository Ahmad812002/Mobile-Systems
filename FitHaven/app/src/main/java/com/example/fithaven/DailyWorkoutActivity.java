package com.example.fithaven;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DailyWorkoutActivity extends AppCompatActivity {

    private List<Workout> allWorkouts;
    private List<Workout> dailyWorkouts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_daily_workout); // You need to create this layout

        LinearLayout container = findViewById(R.id.dailyWorkoutContainer);
        Button backButton = findViewById(R.id.backButton);

        backButton.setOnClickListener(v -> finish());

        // Step 1: Create full workout list
        allWorkouts = new ArrayList<>();
        allWorkouts.add(new Workout("Pushup", "Do 10 pushups", 30));
        allWorkouts.add(new Workout("Squat", "Do 15 squats", 40));
        allWorkouts.add(new Workout("Jumping", "Do jumping jacks", 20));
        allWorkouts.add(new Workout("Plank", "Hold a plank", 60));
        allWorkouts.add(new Workout("Lunges", "Do 10 lunges per leg", 45));
        allWorkouts.add(new Workout("High Knees", "Run in place with high knees for 30 seconds.", 30));
        allWorkouts.add(new Workout("Mountain Climbers", "Drive your knees toward your chest rapidly.", 30));
        allWorkouts.add(new Workout("Bicycle Crunches", "Alternate elbows and knees while lying down.", 45));
        allWorkouts.add(new Workout("Burpees", "Full-body exercise: squat, jump, and push-up.", 40));
        allWorkouts.add(new Workout("Wall Sit", "Lean against a wall with knees at 90°.", 60));
        allWorkouts.add(new Workout("Tricep Dips", "Use a bench or chair to dip your body.", 30));
        allWorkouts.add(new Workout("Jump Squats", "Add a jump to your squats for intensity.", 35));
        allWorkouts.add(new Workout("Side Plank (Left)", "Hold your body on your left side.", 30));
        allWorkouts.add(new Workout("Side Plank (Right)", "Hold your body on your right side.", 30));
        allWorkouts.add(new Workout("Glute Bridges", "Lie down and lift your hips up.", 40));
        allWorkouts.add(new Workout("Sit Ups", "Lie down and lift your torso up with feet steady on ground.", 40));


        // Step 2: Shuffle and get 3 random workouts
        Collections.shuffle(allWorkouts);
        dailyWorkouts = allWorkouts.subList(0, 5);

        // Step 3: Create a button for each
        for (Workout workout : dailyWorkouts) {
            Button btn = new Button(this);
            btn.setText(workout.getName());
            btn.setOnClickListener(v -> openWorkoutDetail(workout));
            container.addView(btn);
        }
    }

    private void openWorkoutDetail(Workout workout) {
        Intent intent = new Intent(this, WorkoutDetailActivity.class);
        intent.putExtra("name", workout.getName());
        intent.putExtra("instructions", workout.getInstructions());
        intent.putExtra("duration", workout.getDurationSeconds());
        startActivity(intent);
    }
}
