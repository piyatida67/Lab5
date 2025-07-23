package com.example.lab4;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class BrowseNoteActivity extends AppCompatActivity {

    EditText searchEditText;
    Button searchButton, backButton;
    ProgressBar loadingProgressBar;
    TextView resultTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_browse_note); // แก้ไขชื่อไฟล์ layout ให้ตรงกัน
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI components
        searchEditText = findViewById(R.id.search_edit_text);
        searchButton = findViewById(R.id.search_button);
        loadingProgressBar = findViewById(R.id.loading_progress_bar);
        resultTextView = findViewById(R.id.result_text_view);
        backButton = findViewById(R.id.back_button);

        // Hide progress bar and clear result text initially
        loadingProgressBar.setVisibility(View.GONE);
        resultTextView.setText("");

        // Set click listener for search button
        searchButton.setOnClickListener(v -> {
            String studentId = searchEditText.getText().toString();
            if (studentId.isEmpty()) {
                Toast.makeText(BrowseNoteActivity.this, "โปรดกรอกรหัสนักศึกษาเพื่อค้นหา", Toast.LENGTH_SHORT).show();
                return;
            }

            // Show progress bar
            loadingProgressBar.setVisibility(View.VISIBLE);
            resultTextView.setText(""); // Clear previous results

            // Simulate a network request or heavy task on a new thread
            new Thread(() -> {
                try {
                    // Simulate a 2-second delay for loading data
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                // Update UI on the main thread after the delay
                runOnUiThread(() -> {
                    loadingProgressBar.setVisibility(View.GONE);
                    resultTextView.setText("ไม่พบข้อมูล");
                });
            }).start();
        });

        // Set click listener for back button
        backButton.setOnClickListener(v -> finish());
    }
}