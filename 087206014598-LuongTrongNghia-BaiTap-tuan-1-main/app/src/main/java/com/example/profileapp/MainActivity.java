package com.example.profileapp;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ImageButton btnBack = findViewById(R.id.btnBack);
        ImageButton btnEdit = findViewById(R.id.btnEdit);

        // hmm_dong
        btnBack.setOnClickListener(v -> finish());

        // Thong_bao
        btnEdit.setOnClickListener(v ->
                Toast.makeText(this, "Chỉnh sửa hồ sơ", Toast.LENGTH_SHORT).show());
    }
}
