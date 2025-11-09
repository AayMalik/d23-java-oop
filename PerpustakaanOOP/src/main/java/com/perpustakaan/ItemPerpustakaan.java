package com.perpustakaan;

public class ItemPerpustakaan {
    protected String judul;
    protected String kodeItem;

    public ItemPerpustakaan(String judul, String kodeItem) {
        this.judul = judul;
        this.kodeItem = kodeItem;
    }

    // Metode yang akan di-Override oleh SubClass
    public void infoItem() {
        System.out.println("Item: " + judul + " (" + kodeItem + ")");
    }
}