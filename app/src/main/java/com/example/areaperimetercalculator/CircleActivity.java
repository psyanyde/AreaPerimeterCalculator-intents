package com.example.areaperimetercalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CircleActivity extends AppCompatActivity {
    private EditText etRadius;
    private TextView tvResult;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_circle);

        Button back = findViewById(R.id.btn_back);
        back.setOnClickListener(v -> finish());

        etRadius = findViewById(R.id.et_ci_radius);
        tvResult = findViewById(R.id.tv_ci_result);
        etRadius.addTextChangedListener(new TW(this::calc));
    }

    private void calc() {
        String rs = val(etRadius);
        if (rs.isEmpty()) { tvResult.setText(""); return; }
        try {
            double r = Double.parseDouble(rs);
            if (r < 0) { tvResult.setText("Radius must be non-negative."); return; }
            tvResult.setText("Area = " + (Math.PI*r*r) + "\nPerimeter = " + (2*Math.PI*r));
        } catch (Exception e) { tvResult.setText("Invalid radius."); }
    }

    private static String val(EditText e){ return e==null? "" : e.getText().toString().trim(); }
    private static class TW implements TextWatcher {
        private final Runnable r; TW(Runnable r){ this.r=r; }
        @Override public void beforeTextChanged(CharSequence s,int a,int b,int c){}
        @Override public void onTextChanged(CharSequence s,int a,int b,int c){ r.run(); }
        @Override public void afterTextChanged(Editable s){}
    }
}
