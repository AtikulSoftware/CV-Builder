package com.devatikul.cvbuilder;

import android.content.Context;
import android.os.Bundle;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintManager;
import android.webkit.WebSettings;
import android.webkit.WebView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.devatikul.cvbuilder.model.CvData;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.Gson;

import java.io.InputStream;

public class PreviewActivity extends AppCompatActivity {

    WebView webView;
    FloatingActionButton downloadBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_preview);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // initialize
        webView = findViewById(R.id.webView);
        downloadBtn = findViewById(R.id.downloadBtn);

        // Get Data from Template Activity
        String json = getIntent().getStringExtra("cvData");
        String templateName = getIntent().getStringExtra("template");

        CvData data = new Gson().fromJson(json, CvData.class);
        String html = loadHTMLFromAssets(templateName);

        html = html.replace("{{name}}", data.name);
        html = html.replace("{{email}}", data.email);
        html = html.replace("{{phone}}", data.phone);
        html = html.replace("{{education}}", data.education);
        html = html.replace("{{experience}}", data.experience);

        // webview settings
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setLoadWithOverviewMode(true);
        webSettings.setUseWideViewPort(true);
        webSettings.setDomStorageEnabled(true);
        webSettings.setDefaultTextEncodingName("utf-8");

        // Optional: zoom support
        webSettings.setSupportZoom(true);
        webSettings.setBuiltInZoomControls(true);
        webSettings.setDisplayZoomControls(false);

        // preview cv design in web view
        webView.loadDataWithBaseURL(null, html, "text/html", "UTF-8", null);

        // download as PDF
        downloadBtn.setOnClickListener(v -> createPdf());

    } // onCreate bundle end here ================

    private String loadHTMLFromAssets(String fileName) {
        try {
            InputStream is = getAssets().open(fileName);
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            return new String(buffer);
        } catch (Exception e) {
            return "";
        }
    }

    private void createPdf() {
        PrintManager printManager = (PrintManager) getSystemService(Context.PRINT_SERVICE);
        PrintDocumentAdapter adapter = webView.createPrintDocumentAdapter("CV");
        printManager.print("CV_File", adapter, new PrintAttributes.Builder().build());
    }

} // public class end here =======================