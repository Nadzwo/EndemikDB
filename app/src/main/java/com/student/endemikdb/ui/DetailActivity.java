package com.student.endemikdb.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.bumptech.glide.Glide;
import com.student.endemikdb.R;
import com.student.endemikdb.data.local.EndemikEntity;
import com.student.endemikdb.repository.EndemikRepository;
import com.student.endemikdb.util.ThemeHelper;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_ID = "extra_id";

    private ImageView ivFoto;
    private TextView tvNama, tvNamaLatin, tvFamili, tvGenus, tvAsal, tvStatus, tvDeskripsi, tvSebaran;
    private Button btnFavorite, btnVideo;

    private EndemikRepository repository;
    private EndemikEntity currentEndemik;
    private ExecutorService executorService;
    private Handler handler;

    // Helper method untuk memanggil activity ini
    public static void start(Context context, String id) {
        Intent intent = new Intent(context, DetailActivity.class);
        intent.putExtra(EXTRA_ID, id);
        context.startActivity(intent);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeHelper.initTheme(this); // Pastikan ikut tema
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        initViews();
        repository = new EndemikRepository(this);
        executorService = Executors.newSingleThreadExecutor();
        handler = new Handler(Looper.getMainLooper());

        String id = getIntent().getStringExtra(EXTRA_ID);
        if (id != null) {
            loadData(id);
        }

        // Toolbar back button
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Detail");
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    private void initViews() {
        ivFoto = findViewById(R.id.ivFoto);
        tvNama = findViewById(R.id.tvNama);
        tvNamaLatin = findViewById(R.id.tvNamaLatin);
        tvFamili = findViewById(R.id.tvFamili);
        tvGenus = findViewById(R.id.tvGenus);
        tvAsal = findViewById(R.id.tvAsal);
        tvStatus = findViewById(R.id.tvStatus);
        tvDeskripsi = findViewById(R.id.tvDeskripsi);
        tvSebaran = findViewById(R.id.tvSebaran);
        btnFavorite = findViewById(R.id.btnFavorite);
        btnVideo = findViewById(R.id.btnVideo);
    }

    private void loadData(String id) {
        if (executorService == null || executorService.isShutdown()) {
            executorService = Executors.newSingleThreadExecutor();
        }
        executorService.execute(() -> {
            if (isFinishing() || isDestroyed()) return;

            if (repository == null) {
                repository = new EndemikRepository(this);
            }
            currentEndemik = repository.getById(id);
            handler.post(() -> {
                if (isFinishing()) return;
                if (currentEndemik != null) {
                    bindData(currentEndemik);
                }
            });
        });
    }

    private void bindData(EndemikEntity data) {
        Glide.with(this).load(data.getFoto()).into(ivFoto);
        tvNama.setText(data.getNama());
        tvNamaLatin.setText(data.getNamaLatin());
        tvFamili.setText(data.getFamili());
        tvGenus.setText(data.getGenus());
        tvAsal.setText(data.getAsal());
        tvDeskripsi.setText(data.getDeskripsi());
        tvSebaran.setText(data.getSebaran());

        // Logic Warna Status Badge
        tvStatus.setText(data.getStatus());
        String status = data.getStatus();
        if (status != null) {
            int color;
            if (status.equalsIgnoreCase("Terancam")) {
                color = getResources().getColor(R.color.status_terancam);
            } else if (status.equalsIgnoreCase("Vulnerabel") || status.equalsIgnoreCase("Rentan")) {
                color = getResources().getColor(R.color.status_vulnerabel);
            } else {
                color = getResources().getColor(R.color.status_aman);
            }
            GradientDrawable drawable = new GradientDrawable();
            drawable.setCornerRadius(12f);
            drawable.setColor(color);
            tvStatus.setBackground(drawable);
            tvStatus.setTextColor(getResources().getColor(R.color.white));
            tvStatus.setPadding(24, 8, 24, 8);
        }

        // Tombol Video
        if (data.getVidio() != null && !data.getVidio().isEmpty() && !data.getVidio().equals("null")) {
            btnVideo.setVisibility(View.VISIBLE);
            btnVideo.setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(data.getVidio()));
                startActivity(intent);
            });
        } else {
            btnVideo.setVisibility(View.GONE);
        }

        // Tombol Favorit
        updateFavoriteButton(data.isFavorite());
        btnFavorite.setOnClickListener(v -> {
            boolean newState = !data.isFavorite();
            data.setFavorite(newState);
            repository.toggleFavorite(data.getId(), newState);
            updateFavoriteButton(newState);
        });
    }

    private void updateFavoriteButton(boolean isFavorite) {
        if (isFavorite) {
            btnFavorite.setText(getString(R.string.remove_favorite));
            btnFavorite.setBackgroundTintList(getResources().getColorStateList(R.color.favorite_active));
        } else {
            btnFavorite.setText(getString(R.string.add_favorite));
            btnFavorite.setBackgroundTintList(getResources().getColorStateList(R.color.favorite_inactive));
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (executorService != null) {
            executorService.shutdown();
        }
        if (repository != null) {
            repository.shutdown();
        }
    }
}