package com.mycompany.laundry.model;

public interface Layanan {
    void lakukanLayanan();
    default String tampilkanInfo() { return "Informasi layanan belum tersedia."; }
}
