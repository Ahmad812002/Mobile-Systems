package com.example.fithaven;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import org.checkerframework.common.reflection.qual.NewInstance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class SignUp extends AppCompatActivity {

    private FirebaseAuth Auth;
    private Button Sign;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_sign_up);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Auth = FirebaseAuth.getInstance();
        Sign = findViewById(R.id.button2);
        EditText EditText = findViewById(R.id.editText);
        EditText Password = findViewById(R.id.editTextTextPassword3);
        EditText Nickname = findViewById(R.id.Nickname);


        Sign.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //Toast.makeText(getApplicationContext(),"hi queen",Toast.LENGTH_SHORT).show();
                String username = EditText.getText().toString().trim().toLowerCase();
                String password = Password.getText().toString().trim();
                String nickname = Nickname.getText().toString().trim();


                if (username.isEmpty() || password.isEmpty())
                {
                    Toast.makeText(getApplicationContext(),"Empty Email Or Password",Toast.LENGTH_SHORT).show();
                }
                else
                {
                    Auth.createUserWithEmailAndPassword(username,password)
                            .addOnCompleteListener(task -> {
                                if (task.isSuccessful()) {
                                    Toast.makeText(SignUp.this, "Account created!", Toast.LENGTH_SHORT).show();
                                    //add every created user to firebase firestore
                                    String userID = Auth.getCurrentUser().getUid();

                                    Map<String,Object> User = new HashMap<>();
                                    User.put("Username", username);
                                    User.put("created_at", com.google.firebase.firestore.FieldValue.serverTimestamp());
                                    User.put("Nickname",nickname);
                                    User.put("history", new ArrayList<>());



                                    FirebaseFirestore db = FirebaseFirestore.getInstance();
                                    db.collection("Users").document(userID).set(User);

                                    Intent y = new Intent(SignUp.this, MainActivity.class);
                                    startActivity(y);



                                } else {
                                    Toast.makeText(SignUp.this, "Error: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                                }
                            });
                }


            }
        });


    }
}