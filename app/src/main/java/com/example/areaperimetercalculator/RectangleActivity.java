package com.example.areaperimetercalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RectangleActivity extends AppCompatActivity {
    private EditText etLen, etWid;
    private TextView tvResult;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rectangle);

        Button back = findViewById(R.id.btn_back);
        back.setOnClickListener(v -> finish());

        etLen = findViewById(R.id.et_rec_length);
        etWid = findViewById(R.id.et_rec_width);
        tvResult = findViewById(R.id.tv_rec_result);
        TextWatcher tw = new TW(this::calc);
        etLen.addTextChangedListener(tw);
        etWid.addTextChangedListener(tw);
    }

    private void calc() {
        String ls = val(etLen), ws = val(etWid);
        if (ls.isEmpty() || ws.isEmpty()) { tvResult.setText(""); return; }
        try {
            double L = Double.parseDouble(ls), W = Double.parseDouble(ws);
            if (L < 0 || W < 0) { tvResult.setText("Values must be non-negative."); return; }
            tvResult.setText("Area = " + (L*W) + "\nPerimeter = " + (2*(L+W)));
        } catch (Exception e) { tvResult.setText("Invalid input."); }
    }

    private static String val(EditText e){ return e==null? "" : e.getText().toString().trim(); }
    private static class TW implements TextWatcher {
        private final Runnable r; TW(Runnable r){ this.r=r; }
        @Override public void beforeTextChanged(CharSequence s,int a,int b,int c){}
        @Override public void onTextChanged(CharSequence s,int a,int b,int c){ r.run(); }
        @Override public void afterTextChanged(Editable s){}
    }
}
