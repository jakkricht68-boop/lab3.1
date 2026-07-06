package com.example.myapplication;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        Note noteA = new Note();
        Note noteB = new Note();

        noteA.title ="Do lab3" ;
        noteA.content ="code" ;
        noteA.createdDate ="6 July 2026" ;
        noteA.getSummary();

        noteB.title ="..." ;
        noteB.content ="..." ;
        noteB.createdDate ="..." ;
        noteB.getSummary();

        User user1 = new User();

        user1.userid =" 39" ;
        user1.name ="jakkrich" ;
        user1.email ="jakkrich.t68@psru.ac.th";
        user1.password ="jakkrich2006" ;
        user1.login();
        user1.logout();
    }
}
