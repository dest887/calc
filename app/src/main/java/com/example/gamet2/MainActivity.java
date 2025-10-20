package com.example.gamet2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private Button challenge, random20, random10, check;
    private TextView good, bad, f1, s2, t3;
    private EditText f4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        good = findViewById(R.id.textView12);
        bad = findViewById(R.id.textView13);
        f1 = findViewById(R.id.textView15);
        s2 = findViewById(R.id.textView16);
        t3 = findViewById(R.id.textView17);
        challenge = findViewById(R.id.button3);
        random20 = findViewById(R.id.button2);
        random10 = findViewById(R.id.button);
        check = findViewById(R.id.button4);
        f4 = findViewById(R.id.textView18);
        random10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                f1.setText(String.valueOf((int) (Math.random() * 10 + 1)));
                t3.setText(String.valueOf((int) (Math.random() * 10 + 1)));
            }
        });

        random20.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                f1.setText(String.valueOf((int) (Math.random() * 10 + 11)));
                t3.setText(String.valueOf((int) (Math.random() * 10 + 11)));
            }
        });
    }
}
