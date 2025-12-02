package com.informatika.bmkg.retrofit;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import com.informatika.bmkg.retrofit.model.Location;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvLokasi;
    private TextView tvTitle;

    // data di setiap level
    private List<Location> provinsiList;
    private Location selectedProvinsi;
    private Location selectedKabupaten;
    private Location selectedKecamatan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvLokasi = findViewById(R.id.rvLokasi);
        tvTitle = findViewById(R.id.tvTitle);

        rvLokasi.setLayoutManager(new LinearLayoutManager(this));

        provinsiList = loadLocations();   // MEMUAT PROVINSI

        showProvinsi(); // tampilkan daftar provinsi
    }


    // =============================
    // 1. LOAD lokasi.json
    // =============================
    private List<Location> loadLocations() {
        try {
            InputStream is = getAssets().open("lokasi.json");
            byte[] buffer = new byte[is.available()];
            is.read(buffer);
            is.close();

            String json = new String(buffer, "UTF-8");
            Type listType = new TypeToken<List<Location>>() {}.getType();

            return new Gson().fromJson(json, listType);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }


    // =============================
    // 2. Tampilkan Level Provinsi
    // =============================
    private void showProvinsi() {
        tvTitle.setText("Pilih Provinsi");

        LocationAdapter adapter = new LocationAdapter(provinsiList, item -> {
            selectedProvinsi = item;
            showKabupaten(item.getKabupaten());
        });
        rvLokasi.setAdapter(adapter);
    }


    // =============================
    // 3. Tampilkan Level Kabupaten
    // =============================
    private void showKabupaten(List<Location> kabList) {
        if (kabList == null) return;

        tvTitle.setText("Pilih Kabupaten / Kota");

        LocationAdapter adapter = new LocationAdapter(kabList, item -> {
            selectedKabupaten = item;
            showKecamatan(item.getKecamatan());
        });
        rvLokasi.setAdapter(adapter);
    }


    // =============================
    // 4. Tampilkan Level Kecamatan
    // =============================
    private void showKecamatan(List<Location> kecList) {
        if (kecList == null) return;

        tvTitle.setText("Pilih Kecamatan");

        LocationAdapter adapter = new LocationAdapter(kecList, item -> {
            selectedKecamatan = item;
            showDesa(item.getDesa());
        });
        rvLokasi.setAdapter(adapter);
    }


    // =============================
    // 5. Tampilkan Level Desa
    // =============================
    private void showDesa(List<Location> desaList) {
        if (desaList == null) return;

        tvTitle.setText("Pilih Kelurahan / Desa");

        LocationAdapter adapter = new LocationAdapter(desaList, item -> {
            Intent intent = new Intent(MainActivity.this, WeatherActivity.class);
            intent.putExtra("kode_wilayah", item.getCode());
            startActivity(intent);
        });

        rvLokasi.setAdapter(adapter);
    }
}