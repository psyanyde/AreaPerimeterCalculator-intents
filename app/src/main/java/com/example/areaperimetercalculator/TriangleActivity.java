package com.example.areaperimetercalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class TriangleActivity extends AppCompatActivity {
    private EditText etBase, etHeight, etA, etB, etC;
    private TextView tvResult;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_triangle);

        Button back = findViewById(R.id.btn_back);
        back.setOnClickListener(v -> finish());

        etBase = findViewById(R.id.et_tr_base);
        etHeight = findViewById(R.id.et_tr_height);
        etA = findViewById(R.id.et_tr_a);
        etB = findViewById(R.id.et_tr_b);
        etC = findViewById(R.id.et_tr_c);
        tvResult = findViewById(R.id.tv_tr_result);

        TextWatcher tw = new TW(this::calc);
        etBase.addTextChangedListener(tw);
        etHeight.addTextChangedListener(tw);
        etA.addTextChangedListener(tw);
        etB.addTextChangedListener(tw);
        etC.addTextChangedListener(tw);
    }

    private void calc() {
        String b = v(etBase), h = v(etHeight);
        String as = v(etA), bs = v(etB), cs = v(etC);
        StringBuilder out = new StringBuilder();

        if (!b.isEmpty() && !h.isEmpty()) {
            try {
                double base = Double.parseDouble(b), height = Double.parseDouble(h);
                if (base < 0 || height < 0) out.append("Area: base/height must be non-negative");
                else out.append("Area = ").append(0.5 * base * height);
            } catch (Exception e) { out.append("Area: invalid base/height"); }
        }

        if (!as.isEmpty() && !bs.isEmpty() && !cs.isEmpty()) {
            try {
                double A = Double.parseDouble(as), B = Double.parseDouble(bs), C = Double.parseDouble(cs);
                if (A < 0 || B < 0 || C < 0) app(out, "Perimeter: sides must be non-negative");
                else if (A + B <= C || A + C <= B || B + C <= A) app(out, "Perimeter: invalid triangle");
                else app(out, "Perimeter = " + (A + B + C));
            } catch (Exception e) { app(out, "Perimeter: invalid sides"); }
        }

        if (out.length() == 0) out.append("Enter base+height and/or all three sides.");
        tvResult.setText(out.toString());
    }

    private static String v(EditText e){ return e==null? "" : e.getText().toString().trim(); }
    private static void app(StringBuilder sb, String t){ if (sb.length()>0) sb.append("\n"); sb.append(t); }
    private static class TW implements TextWatcher {
        private final Runnable r; TW(Runnable r){ this.r=r; }
        @Override public void beforeTextChanged(CharSequence s,int a,int b,int c){}
        @Override public void onTextChanged(CharSequence s,int a,int b,int c){ r.run(); }
        @Override public void afterTextChanged(Editable s){}
    }
}
