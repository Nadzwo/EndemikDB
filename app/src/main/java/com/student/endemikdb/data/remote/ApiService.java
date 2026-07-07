package com.student.endemikdb.data.remote;

import com.student.endemikdb.model.Endemik;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {

    @GET("hendroprwk08/data_endemik/main/endemik.json")
    Call<List<Endemik>> getEndemikData();
}