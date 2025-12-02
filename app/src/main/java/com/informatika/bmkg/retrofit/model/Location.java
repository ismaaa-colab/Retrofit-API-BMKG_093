package com.informatika.bmkg.retrofit.model;

import java.util.List;

public class Location {

    private String code;
    private String name;

    private List<Location> kabupaten;   // level 2
    private List<Location> kecamatan;   // level 3
    private List<Location> desa;        // level 4 (kelurahan/desa)

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public List<Location> getKabupaten() {
        return kabupaten;
    }

    public List<Location> getKecamatan() {
        return kecamatan;
    }

    public List<Location> getDesa() {
        return desa;
    }

    // helpers untuk mengetahui level
    public boolean isProvinsi() {
        return kabupaten != null;
    }

    public boolean isKabupaten() {
        return kecamatan != null;
    }

    public boolean isKecamatan() {
        return desa != null;
    }

    public boolean isDesa() {
        return kabupaten == null && kecamatan == null && desa == null;
    }
}
