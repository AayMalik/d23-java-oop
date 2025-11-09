package com.perpustakaan;

// Majalah implement interface dan extends SuperClass
public class Majalah extends ItemPerpustakaan implements PunyaPeriodeTerbit {
    private String edisiBulan;

    public Majalah(String judul, String kodeItem, String edisiBulan) {
        super(judul, kodeItem);
        this.edisiBulan = edisiBulan;
    }

    // Implementasi wajib dari interface (Abstraction)
    @Override
    public void cekPeriode() {
        System.out.println("Majalah ini terbitan bulanan, Edisi: " + edisiBulan);
    }
}