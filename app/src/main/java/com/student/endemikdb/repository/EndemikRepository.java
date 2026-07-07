package com.student.endemikdb.repository;

import android.content.Context;

import com.student.endemikdb.data.local.EndemikDao;
import com.student.endemikdb.data.local.EndemikDatabase;
import com.student.endemikdb.data.local.EndemikEntity;
import com.student.endemikdb.data.remote.ApiConfig;
import com.student.endemikdb.data.remote.ApiService;
import com.student.endemikdb.model.Endemik;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EndemikRepository {

    private final EndemikDao endemikDao;
    private final ApiService apiService;
    private final ExecutorService executorService;

    public EndemikRepository(Context context) {
        this.endemikDao = EndemikDatabase.getInstance(context).endemikDao();
        this.apiService = ApiConfig.getApiService();
        this.executorService = Executors.newSingleThreadExecutor();
    }

    // Konversi dari model API ke Entity Room
    private EndemikEntity toEntity(Endemik endemik) {
        EndemikEntity entity = new EndemikEntity();
        entity.setId(endemik.getId());
        entity.setTipe(endemik.getTipe());
        entity.setNama(endemik.getNama());
        entity.setNamaLatin(endemik.getNamaLatin());
        entity.setFamili(endemik.getFamili());
        entity.setGenus(endemik.getGenus());
        entity.setDeskripsi(endemik.getDeskripsi());
        entity.setAsal(endemik.getAsal());
        entity.setSebaran(endemik.getSebaran());
        entity.setFoto(endemik.getFoto());
        entity.setSumberFoto(endemik.getSumberFoto());
        entity.setVidio(endemik.getVidio());
        entity.setSumberVidio(endemik.getSumberVidio());
        entity.setStatus(endemik.getStatus());
        entity.setFavorite(false);
        return entity;
    }

    // Fetch dari API dan simpan ke Room
    public void fetchAndSaveData(ApiCallback callback) {
        apiService.getEndemikData().enqueue(new retrofit2.Callback<List<Endemik>>() {
            @Override
            public void onResponse(retrofit2.Call<List<Endemik>> call, retrofit2.Response<List<Endemik>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    executorService.execute(() -> {
                        // 1. Ambil ID favorit yang sudah ada
                        List<String> favoriteIds = endemikDao.getFavoriteIds();

                        List<EndemikEntity> entityList = new ArrayList<>();
                        for (Endemik endemik : response.body()) {
                            EndemikEntity entity = toEntity(endemik);
                            // 2. Jika ID ada di daftar favorit, set isFavorite ke true
                            if (favoriteIds.contains(entity.getId())) {
                                entity.setFavorite(true);
                            }
                            entityList.add(entity);
                        }

                        // 3. Update database
                        endemikDao.deleteAll();
                        endemikDao.insertAll(entityList);

                        callback.onSuccess();
                    });
                } else {
                    callback.onError("Gagal memuat data");
                }
            }

            @Override
            public void onFailure(retrofit2.Call<List<Endemik>> call, Throwable t) {
                callback.onError(t.getMessage());
            }
        });
    }

    public void shutdown() {
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    // Get all data dari Room
    public List<EndemikEntity> getAllEndemik() {
        return endemikDao.getAllEndemik();
    }

    // Get by tipe
    public List<EndemikEntity> getByTipe(String tipe) {
        return endemikDao.getByTipe(tipe);
    }

    // Search by nama
    public List<EndemikEntity> searchByNama(String query) {
        return endemikDao.searchByNama(query);
    }

    // Search by tipe and nama
    public List<EndemikEntity> searchByTipeAndNama(String tipe, String query) {
        return endemikDao.searchByTipeAndNama(tipe, query);
    }

    // Get favorites
    public List<EndemikEntity> getFavorites() {
        return endemikDao.getFavorites();
    }

    // Get by id
    public EndemikEntity getById(String id) {
        return endemikDao.getById(id);
    }

    // Toggle favorite
    public void toggleFavorite(String id, boolean isFavorite) {
        executorService.execute(() -> {
            endemikDao.updateFavorite(isFavorite, id);
        });
    }

    // Interface callback
    public interface ApiCallback {
        void onSuccess();
        void onError(String message);
    }
}