package com.example.fithaven;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;



import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Sensor2 extends AppCompatActivity implements SensorEventListener {

    private Button SensorButton;
    private boolean isGoingDown;

    private boolean isCounting = false;

    private long lastCountTime = 0;

    private TextView Counter;

    private int numCount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sensor2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        SensorButton = findViewById(R.id.button6);
        Counter = findViewById(R.id.textView9);


        SensorManager sensor = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        Sensor PushUpCounterSensor = sensor.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);

        if(PushUpCounterSensor==null)
        {
            Toast.makeText(Sensor2.this, "error activating sensor", Toast.LENGTH_LONG).show();
        }
        else
        {
            sensor.registerListener(Sensor2.this, PushUpCounterSensor, SensorManager.SENSOR_DELAY_NORMAL);
            Toast.makeText(Sensor2.this, "sensor is working", Toast.LENGTH_LONG).show();
        }


        SensorButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(!isCounting)
                {
                    isCounting = true;
                    SensorButton.setText("Stop Counting");
                }
                else
                {
                    isCounting = false;
                    SensorButton.setText("Start Counting");
                }

            }
        });
    }

    public void onSensorChanged(SensorEvent event) {
        float z = event.values[2];//movement along z axis
        long currentTime = System.currentTimeMillis();
        if(isCounting){

            if(z <  7.0)
            {
                isGoingDown = true;
            }
            else if(isGoingDown && z > 9.5 && (currentTime - lastCountTime) > 800)
            {
                isGoingDown = false;
                numCount++;
                lastCountTime = currentTime;
                String counter = String.valueOf(numCount);
                Counter.setText(counter);


            }

        }
    }

    public void onAccuracyChanged(Sensor sensor, int accuracy) {
        // empty as it is not needed for push up counting
    }
}
