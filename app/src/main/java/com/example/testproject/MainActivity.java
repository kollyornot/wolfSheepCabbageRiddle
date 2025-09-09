package com.example.testproject;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView text;
    Button button;
    Integer counter = 0;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        text = findViewById(R.id.text);
        button = findViewById(R.id.button);
        prefs = getSharedPreferences("clickerApp", MODE_PRIVATE);
        counter = prefs.getInt("counter", 0);
        button.setOnClickListener(view->{
            counter++;
            prefs.edit().putInt("counter", counter).apply();
            text.setText(counter.toString());
            if(counter % 10 == 0){
                Toast.makeText(this,"bleeh!!:P", Toast.LENGTH_SHORT).show();
            }

        });

    }
}