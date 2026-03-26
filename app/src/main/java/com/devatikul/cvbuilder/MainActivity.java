package com.devatikul.cvbuilder;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.devatikul.cvbuilder.model.CvData;
import com.google.gson.Gson;

public class MainActivity extends AppCompatActivity {

    EditText name, email, phone, education, experience;
    Button nextBtn;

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

        // initialize
        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        phone = findViewById(R.id.phone);
        education = findViewById(R.id.education);
        experience = findViewById(R.id.experience);
        nextBtn = findViewById(R.id.nextBtn);

        // onClick to go Template Selection Page
        nextBtn.setOnClickListener(v -> {
            CvData data = new CvData();
            data.name = name.getText().toString();
            data.email = email.getText().toString();
            data.phone = phone.getText().toString();
            data.education = education.getText().toString();
            data.experience = experience.getText().toString();

            Intent intent = new Intent(this, TemplateActivity.class);
            intent.putExtra("cvData", new Gson().toJson(data));
            startActivity(intent);
        });

    } // onCreate bundle end here ===================


} // public class end here ==========================