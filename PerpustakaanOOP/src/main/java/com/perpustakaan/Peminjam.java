package com.perpustakaan;

public class Peminjam {
    private String nama;
    private int idAnggota;
    private int maksPinjam;

    public Peminjam(String nama, int idAnggota, int maksPinjam) {
        this.nama = nama;
        this.idAnggota = idAnggota;
        this.maksPinjam = maksPinjam;
    }

    // 2. Public Getter
    public String getNama() {
        return nama;
    }

    // 3. Public Setter dengan kontrol
    public void setMaksPinjam(int batasBaru) {
        if (batasBaru < 10) {
            // Hanya izinkan batas pinjam kurang dari 10
            this.maksPinjam = batasBaru;
            System.out.println(nama + ": Batas pinjam diperbarui menjadi " + batasBaru);
        } else {
            System.out.println("Gagal: Batas pinjam tidak boleh lebih dari 9!");
        }
    }
}