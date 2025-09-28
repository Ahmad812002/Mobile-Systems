package com.example.fithaven;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class StepCounterActivity extends AppCompatActivity implements SensorEventListener {

    private Button toggleButton;
    private Button resetButton;
    private TextView stepCountView;

    private SensorManager sensorManager;
    private Sensor stepCounterSensor;

    private int stepCount = 0;
    private boolean isCounting = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_step_counter);

        // UI elements
        toggleButton = findViewById(R.id.button3);
        resetButton = findViewById(R.id.button4);
        stepCountView = findViewById(R.id.textView8);

        stepCountView.setText("0");

        // Sensor setup
        sensorManager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        stepCounterSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_DETECTOR);

        if (checkSelfPermission(Manifest.permission.ACTIVITY_RECOGNITION)
                != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.ACTIVITY_RECOGNITION}, 1);
        }


        if (stepCounterSensor == null) {
            Toast.makeText(this, "Step counter not available on this device", Toast.LENGTH_LONG).show();
        } else {
            Log.d("StepCounterActivity", "Step detector sensor found!");
        }


        // Toggle start/stop counting
        toggleButton.setOnClickListener(v -> {
            isCounting = !isCounting;
            if (isCounting) {
                toggleButton.setText("Stop Counting");
            } else {
                toggleButton.setText("Start Counting");
            }
        });

        resetButton.setOnClickListener(v -> {
            stepCount = 0;
            stepCountView.setText("0");
        });
    }


    //Called automatically when your activity comes to the foreground (when the user sees it and can interact)
    //you open your activity or come back to it after switching apps.
    @Override
    protected void onResume() {
        super.onResume();
        if (stepCounterSensor != null) {
            sensorManager.registerListener(this, stepCounterSensor, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }


    //stops listening when the activity goes to the background (to save battery).
    @Override
    protected void onPause() {
        super.onPause();
        sensorManager.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (isCounting && event.sensor.getType() == Sensor.TYPE_STEP_DETECTOR) {
            stepCount++;
            stepCountView.setText(String.valueOf(stepCount));

            // Debugging
            Toast.makeText(this, "Step detected!", Toast.LENGTH_SHORT).show();

        }
    }


    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        // Not needed for step detection, but must be implemented
    }

}

