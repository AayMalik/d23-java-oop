package com.perpustakaan;

public class BukuFiksi extends ItemPerpustakaan {
    private String genre;

    public BukuFiksi(String judul, String kodeItem, String genre) {
        // Memanggil constructor SuperClass
        super(judul, kodeItem);
        this.genre = genre;
    }

    // Metode Overriding dari SuperClass
    @Override
    public void infoItem() {
        System.out.println("Buku Fiksi: " + judul + " | Genre: " + genre);
    }
    // Metode spesifik
    public void bacaBabAwal() {
        System.out.println("Membaca bab awal dari buku " + this.judul + "...");
    }
}