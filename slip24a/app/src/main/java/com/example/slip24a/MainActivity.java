package com.example.slip24a;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    EditText editText;
    Button upper, lower;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editText = findViewById(R.id.editTextText);
        upper = findViewById(R.id.buttonUpper);
        lower = findViewById(R.id.buttonLower);

        upper.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String str = editText.getText().toString();
                Toast.makeText(MainActivity.this,
                        str.toUpperCase(),
                        Toast.LENGTH_SHORT).show();
            }
        });

        lower.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String str = editText.getText().toString();
                Toast.makeText(MainActivity.this,
                        str.toLowerCase(),
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}