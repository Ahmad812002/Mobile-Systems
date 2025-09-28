package com.example.fithaven;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

//business logic --> loads data

public class WorkoutActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    List<Workout> workoutList;

    Button backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_workout);

        recyclerView = findViewById(R.id.workoutRecyclerView);
        workoutList = new ArrayList<>();

        backButton = findViewById(R.id.backButton);

        // Original 5 workouts
        workoutList.add(new Workout("10 Push-ups", "Do 10 push-ups with proper form.", 30));
        workoutList.add(new Workout("15 Squats", "Keep your back straight, go down to 90 degrees.", 40));
        workoutList.add(new Workout("20 Jumping Jacks", "Jump and clap overhead, repeat.", 30));
        workoutList.add(new Workout("Plank", "Hold a plank", 60));
        workoutList.add(new Workout("Lunges", "Do 10 lunges per leg", 45));
        workoutList.add(new Workout("High Knees", "Run in place with high knees for 30 seconds.", 30));
        workoutList.add(new Workout("Mountain Climbers", "Drive your knees toward your chest rapidly.", 30));
        workoutList.add(new Workout("Bicycle Crunches", "Alternate elbows and knees while lying down.", 45));
        workoutList.add(new Workout("Burpees", "Full-body exercise: squat, jump, and push-up.", 40));
        workoutList.add(new Workout("Wall Sit", "Lean against a wall with knees at 90°.", 60));
        workoutList.add(new Workout("Tricep Dips", "Use a bench or chair to dip your body.", 30));
        workoutList.add(new Workout("Jump Squats", "Add a jump to your squats for intensity.", 35));
        workoutList.add(new Workout("Side Plank (Left)", "Hold your body on your left side.", 30));
        workoutList.add(new Workout("Side Plank (Right)", "Hold your body on your right side.", 30));
        workoutList.add(new Workout("Glute Bridges", "Lie down and lift your hips up.", 40));
        workoutList.add(new Workout("Sit Ups", "Lie down and lift your torso up with feet steady on ground.", 40));

        WorkoutAdapter workoutAdapter = new WorkoutAdapter(this, workoutList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(workoutAdapter);

        Button dailyWorkoutButton = findViewById(R.id.dailyWorkoutButton);
        dailyWorkoutButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, DailyWorkoutActivity.class);
            startActivity(intent);
        });

        backButton.setOnClickListener(v -> finish());
    }
}
