package com.example.areaperimetercalculator;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnSquare = findViewById(R.id.btn_square);
        Button btnRectangle = findViewById(R.id.btn_rectangle);
        Button btnTriangle = findViewById(R.id.btn_triangle);
        Button btnCircle = findViewById(R.id.btn_circle);

        btnSquare.setOnClickListener(v -> startActivity(new Intent(this, SquareActivity.class)));
        btnRectangle.setOnClickListener(v -> startActivity(new Intent(this, RectangleActivity.class)));
        btnTriangle.setOnClickListener(v -> startActivity(new Intent(this, TriangleActivity.class)));
        btnCircle.setOnClickListener(v -> startActivity(new Intent(this, CircleActivity.class)));
    }
}
