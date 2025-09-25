package com.example.areaperimetercalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SquareActivity extends AppCompatActivity {
    private EditText etSide;
    private TextView tvResult;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_square);

        Button back = findViewById(R.id.btn_back);
        back.setOnClickListener(v -> finish());

        etSide = findViewById(R.id.et_sq_side);
        tvResult = findViewById(R.id.tv_sq_result);
        etSide.addTextChangedListener(new TW(this::calc));
    }

    private void calc() {
        String s = val(etSide);
        if (s.isEmpty()) { tvResult.setText(""); return; }
        try {
            double side = Double.parseDouble(s);
            if (side < 0) { tvResult.setText("Side must be non-negative."); return; }
            tvResult.setText("Area = " + (side*side) + "\nPerimeter = " + (4*side));
        } catch (Exception e) { tvResult.setText("Invalid side."); }
    }

    private static String val(EditText e){ return e==null? "" : e.getText().toString().trim(); }
    private static class TW implements TextWatcher {
        private final Runnable r; TW(Runnable r){ this.r=r; }
        @Override public void beforeTextChanged(CharSequence s,int a,int b,int c){}
        @Override public void onTextChanged(CharSequence s,int a,int b,int c){ r.run(); }
        @Override public void afterTextChanged(Editable s){}
    }
}
