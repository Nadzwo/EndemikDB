package com.student.endemikdb.data.local;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface EndemikDao {

    @Query("SELECT * FROM endemik")
    List<EndemikEntity> getAllEndemik();

    @Query("SELECT * FROM endemik WHERE tipe = :tipe")
    List<EndemikEntity> getByTipe(String tipe);

    @Query("SELECT * FROM endemik WHERE nama LIKE '%' || :query || '%'")
    List<EndemikEntity> searchByNama(String query);

    @Query("SELECT * FROM endemik WHERE tipe = :tipe AND nama LIKE '%' || :query || '%'")
    List<EndemikEntity> searchByTipeAndNama(String tipe, String query);

    @Query("SELECT * FROM endemik WHERE isFavorite = 1")
    List<EndemikEntity> getFavorites();

    @Query("SELECT id FROM endemik WHERE isFavorite = 1")
    List<String> getFavoriteIds();

    @Query("SELECT * FROM endemik WHERE id = :id")
    EndemikEntity getById(String id);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<EndemikEntity> endemikList);

    @Query("UPDATE endemik SET isFavorite = :isFavorite WHERE id = :id")
    void updateFavorite(boolean isFavorite, String id);

    @Query("DELETE FROM endemik")
    void deleteAll();
}