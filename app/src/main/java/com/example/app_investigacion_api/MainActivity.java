package com.example.app_investigacion_api;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;


import androidx.appcompat.app.AppCompatActivity;


import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private TextView titleTextView, bodyTextView;
  private EditText idEditText;
    private Button getDataButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        titleTextView = findViewById(R.id.title_textView);
        bodyTextView = findViewById(R.id.body_textView);
        getDataButton = findViewById(R.id.getData_button);
        idEditText = findViewById(R.id.idInput);

        getDataButton.setOnClickListener(view -> getData());
    }

    private void getData() {
        String idText = idEditText.getText().toString().trim();

        if (idText.isEmpty()) {
            Toast.makeText(this, "Por favor ingresa un ID", Toast.LENGTH_SHORT).show();
            return;
        }

        int id = Integer.parseInt(idText);
        ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Please wait");
        progressDialog.show();

        RetrofitInstance.getApiInterface().getData(id).enqueue(new Callback<ResponseData>() {
            @Override
            public void onResponse(Call<ResponseData> call, Response<ResponseData> response) {
                ResponseData responseData = response.body();
                if (responseData != null) {
                    titleTextView.setText(responseData.getName());
                    bodyTextView.setText(responseData.getDescription());
                }
                progressDialog.dismiss();
            }

            @Override
            public void onFailure(Call<ResponseData> call, Throwable t) {
                Toast.makeText(MainActivity.this, t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
                progressDialog.dismiss();
            }
        });
    }
}