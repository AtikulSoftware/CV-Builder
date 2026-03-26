package com.devatikul.cvbuilder;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TemplateActivity extends AppCompatActivity {

    Button template1Btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_template);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // initialize
        template1Btn = findViewById(R.id.template1Btn);

        // get (cvData) data form MainActivity
        String json = getIntent().getStringExtra("cvData");

        // select template (template 1)
        template1Btn.setOnClickListener(v -> {
            Intent intent = new Intent(this, PreviewActivity.class);
            intent.putExtra("cvData", json);
            intent.putExtra("template", "template1.html");
            startActivity(intent);
        });

    } // onCreate bundle end here ==============


} // public class end here =====================