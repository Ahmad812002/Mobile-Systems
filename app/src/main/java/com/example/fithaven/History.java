package com.example.fithaven;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class History extends AppCompatActivity {

    private FirebaseAuth Auth;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //content can extend behind the system bars
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_history);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Auth = FirebaseAuth.getInstance();
        String userID = Auth.getCurrentUser().getUid();
        FirebaseFirestore db = FirebaseFirestore.getInstance();
        LinearLayout historyContainer = findViewById(R.id.historyContainer);

        db.collection("Users").document(userID).get()
                .addOnSuccessListener(documentSnapshot -> {
                    if (documentSnapshot.exists()) {
                        List<Map<String, Object>> historyList = (List<Map<String, Object>>) documentSnapshot.get("history");
                        if (historyList != null) {

                            for (Map<String, Object> workout : historyList) {

                                String name = (String) workout.get("name");
                                TextView tv = new TextView(this);
                                tv.setText("• " + name);
                                historyContainer.addView(tv);


                            }


                        }
                    }
                })
                .addOnFailureListener(e -> {
                    // Optional: handle errors
                });
    }
}
