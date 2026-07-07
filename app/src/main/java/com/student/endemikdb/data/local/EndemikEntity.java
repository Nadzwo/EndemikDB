package com.student.endemikdb.data.local;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "endemik")
public class EndemikEntity {

    @PrimaryKey
    @NonNull
    private String id;

    private String tipe;
    private String nama;

    @ColumnInfo(name = "nama_latin")
    private String namaLatin;

    private String famili;
    private String genus;
    private String deskripsi;
    private String asal;
    private String sebaran;
    private String foto;

    @ColumnInfo(name = "sumber_foto")
    private String sumberFoto;

    private String vidio;

    @ColumnInfo(name = "sumber_vidio")
    private String sumberVidio;

    private String status;

    @ColumnInfo(defaultValue = "0")
    private boolean isFavorite;

    // Getters
    @NonNull
    public String getId() { return id; }
    public String getTipe() { return tipe; }
    public String getNama() { return nama; }
    public String getNamaLatin() { return namaLatin; }
    public String getFamili() { return famili; }
    public String getGenus() { return genus; }
    public String getDeskripsi() { return deskripsi; }
    public String getAsal() { return asal; }
    public String getSebaran() { return sebaran; }
    public String getFoto() { return foto; }
    public String getSumberFoto() { return sumberFoto; }
    public String getVidio() { return vidio; }
    public String getSumberVidio() { return sumberVidio; }
    public String getStatus() { return status; }
    public boolean isFavorite() { return isFavorite; }

    // Setters
    public void setId(@NonNull String id) { this.id = id; }
    public void setTipe(String tipe) { this.tipe = tipe; }
    public void setNama(String nama) { this.nama = nama; }
    public void setNamaLatin(String namaLatin) { this.namaLatin = namaLatin; }
    public void setFamili(String famili) { this.famili = famili; }
    public void setGenus(String genus) { this.genus = genus; }
    public void setDeskripsi(String deskripsi) { this.deskripsi = deskripsi; }
    public void setAsal(String asal) { this.asal = asal; }
    public void setSebaran(String sebaran) { this.sebaran = sebaran; }
    public void setFoto(String foto) { this.foto = foto; }
    public void setSumberFoto(String sumberFoto) { this.sumberFoto = sumberFoto; }
    public void setVidio(String vidio) { this.vidio = vidio; }
    public void setSumberVidio(String sumberVidio) { this.sumberVidio = sumberVidio; }
    public void setStatus(String status) { this.status = status; }
    public void setFavorite(boolean favorite) { isFavorite = favorite; }
}