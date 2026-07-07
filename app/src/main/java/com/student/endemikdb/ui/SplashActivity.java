package com.student.endemikdb.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.student.endemikdb.R;
import com.student.endemikdb.repository.EndemikRepository;
import com.student.endemikdb.util.Helper;
import com.student.endemikdb.util.ThemeHelper;

public class SplashActivity extends AppCompatActivity {

    private LinearLayout layoutLoading, layoutError;
    private Button btnRetry;
    private EndemikRepository repository;
    private Handler handler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Inisialisasi tema awal sebelum set content view
        ThemeHelper.initTheme(this);

        setContentView(R.layout.activity_splash);

        layoutLoading = findViewById(R.id.layoutLoading);
        layoutError = findViewById(R.id.layoutError);
        btnRetry = findViewById(R.id.btnRetry);

        repository = new EndemikRepository(this);
        handler = new Handler(Looper.getMainLooper());

        btnRetry.setOnClickListener(v -> checkConnectionAndLoad());

        // Jalankan saat pertama kali dibuka
        checkConnectionAndLoad();
    }

    private void checkConnectionAndLoad() {
        if (Helper.isNetworkAvailable(this)) {
            showLoading();
            repository.fetchAndSaveData(new EndemikRepository.ApiCallback() {
                @Override
                public void onSuccess() {
                    handler.post(() -> {
                        Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                        startActivity(intent);
                        finish();
                    });
                }

                @Override
                public void onError(String message) {
                    handler.post(() -> showError());
                }
            });
        } else {
            showError();
        }
    }

    private void showLoading() {
        layoutLoading.setVisibility(View.VISIBLE);
        layoutError.setVisibility(View.GONE);
    }

    private void showError() {
        layoutLoading.setVisibility(View.GONE);
        layoutError.setVisibility(View.VISIBLE);
    }
}