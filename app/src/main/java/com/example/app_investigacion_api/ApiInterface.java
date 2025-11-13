package com.example.app_investigacion_api;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface ApiInterface {
    @GET("{id}")
    Call<ResponseData> getData(@Path("id") int id);
}
