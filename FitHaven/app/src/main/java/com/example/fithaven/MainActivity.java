package com.example.fithaven;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

public class MainActivity extends AppCompatActivity {

    private FirebaseAuth Auth;
    private Button Log;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText email = findViewById(R.id.editText);
        EditText password = findViewById(R.id.editTextTextPassword);
        Log = findViewById(R.id.button);
        Auth = FirebaseAuth.getInstance();
        TextView textView = findViewById(R.id.textView4);
        SessionManager s = SessionManager.getInstance();

        Log.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String Username = email.getText().toString().trim().toLowerCase();
                String PasswordStr = password.getText().toString().trim();

                if (Username.isEmpty() || PasswordStr.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Empty Email Or Password", Toast.LENGTH_SHORT).show();
                } else {
                    Auth.signInWithEmailAndPassword(Username, PasswordStr)
                            .addOnCompleteListener(task -> {
                                if (task.isSuccessful()) {
                                    String userID = Auth.getCurrentUser().getUid();
                                    FirebaseFirestore db = FirebaseFirestore.getInstance();
                                    s.SetCurrentUser(userID);
                                    s.setLoggedIn(true);


                                    db.collection("Users").document(userID).get()
                                            .addOnSuccessListener(documentSnapshot -> {
                                                if (documentSnapshot.exists()) {
                                                    String nickname = documentSnapshot.getString("Nickname");
                                                    if (nickname == null) {
                                                        // Fallback if saved as "Username" instead
                                                        nickname = documentSnapshot.getString("Username");
                                                    }
                                                    if (nickname != null) {
                                                        Intent y = new Intent(MainActivity.this, HomeActivity.class);
                                                        y.putExtra("Nickname", nickname);
                                                        startActivity(y);
                                                    } else {
                                                        Toast.makeText(getApplicationContext(), "Nickname not found.", Toast.LENGTH_SHORT).show();
                                                    }
                                                } else {
                                                    Toast.makeText(getApplicationContext(), "User data not found in Firestore.", Toast.LENGTH_SHORT).show();
                                                }
                                            })
                                            .addOnFailureListener(e -> {
                                                Toast.makeText(getApplicationContext(), "Error fetching nickname: " + e.getMessage(), Toast.LENGTH_LONG).show();
                                            });
                                } else {
                                    Toast.makeText(getApplicationContext(), "Login failed: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                                }
                            });
                }
            }
        });

        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent x = new Intent(MainActivity.this, SignUp.class);
                startActivity(x);
            }
        });
    }
}
