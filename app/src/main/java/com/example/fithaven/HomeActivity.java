package com.example.fithaven;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.content.Intent;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.ktx.Firebase;

import org.checkerframework.checker.units.qual.N;

public class HomeActivity extends AppCompatActivity {

    TextView textView;
    Button button;
    Button button2;

    Button button3;

    Button button4;

    Button WorkOut;

    private FirebaseAuth Auth;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Auth = FirebaseAuth.getInstance();
        button = findViewById(R.id.button4);
        button2 = findViewById(R.id.button5);
        button3 = findViewById(R.id.button6);
        button4 = findViewById(R.id.button8);
        textView = findViewById(R.id.textView6);
        WorkOut = findViewById(R.id.button7);
        Intent y = getIntent();
        String Nickname = y.getStringExtra("Nickname");
        //managing session data
        SessionManager s = SessionManager.getInstance();

        textView.setText("Welcome Back" + " " + Nickname);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent y = new Intent(HomeActivity.this, StepCounterActivity.class);
                startActivity(y);
            }
        });

        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Auth.signOut();
                s.RemoveCurrentUser();
                s.setLoggedIn(false);
                Intent y = new Intent(HomeActivity.this,MainActivity.class);
                startActivity(y);
            }
        });

        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent y = new Intent(HomeActivity.this,Sensor2.class);
                startActivity(y);
            }
        });

        WorkOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent y = new Intent(HomeActivity.this,WorkoutActivity.class);
                startActivity(y);

            }
        });

        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent y = new Intent(HomeActivity.this, History.class);
                startActivity(y);
            }
        });
    }
}