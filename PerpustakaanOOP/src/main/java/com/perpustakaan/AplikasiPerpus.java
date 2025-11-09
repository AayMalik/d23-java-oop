package com.perpustakaan;
public class AplikasiPerpus {
    // Ini mendemonstrasikan Polymorphism
    public static void tampilkanInfo(ItemPerpustakaan item) {
        // Memanggil metode yang di-override (Polymorphism)
        item.infoItem();
    }

    public static void main(String[] args) {
        System.out.println("1. ENCAPSULATION");
        Peminjam a1 = new Peminjam("Meylinda", 101, 9);
        System.out.println("Peminjam: " + a1.getNama());
        a1.setMaksPinjam(3); // Berhasil
        a1.setMaksPinjam(15); // Gagal (kontrol dari setter)

        System.out.println("\n 2. INHERITANCE & ABSTRACTION");

        // Objek Inheritance
        BukuFiksi buku1 = new BukuFiksi("Anak Semua Bangsa", "BF001", "Sejarah Fiksi");
        buku1.bacaBabAwal(); // Metode spesifik

        // Objek Abstraction (implementasi interface)
        Majalah majalah1 = new Majalah("Tempo", "M003", "Desember 2025");
        majalah1.cekPeriode(); // Metode dari interface

        System.out.println("\n 3. POLYMORPHISM");

        // Membuat referensi SuperClass untuk menampung SubClass berbeda
        ItemPerpustakaan i1 = buku1;
        ItemPerpustakaan i2 = majalah1;

        // Memanggil fungsi yang sama dengan tipe berbeda
        tampilkanInfo(i1);
        tampilkanInfo(i2);

        // Array Polymorphic (Mengumpulkan berbagai tipe item)
        ItemPerpustakaan[] koleksi = {
                new BukuFiksi("Laskar Pelangi", "BF002", "Novel"),
                new Majalah("National Geographic", "M004", "Januari 2026")
        };
        System.out.println("\n Koleksi Item");
        for (ItemPerpustakaan item : koleksi) {
            tampilkanInfo(item);
        }
    }
}