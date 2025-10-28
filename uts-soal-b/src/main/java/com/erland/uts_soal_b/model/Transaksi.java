package com.erland.uts_soal_b.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Transaksi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long kodeTransaksi;
    private String nasabah;
    private Double jumlahPinjaman;
    private Double bunga;
    private Integer lamaPinjaman;
    private Double angsuranPerbulan;
    private Double totalPinjaman;

    public Long getKodeTransaksi() {
        return kodeTransaksi;
    }

    public void setKodeTransaksi(Long kodeTransaksi) {
        this.kodeTransaksi = kodeTransaksi;
    }

    public String getNasabah() {
        return nasabah;
    }

    public void setNasabah(String nasabah) {
        this.nasabah = nasabah;
    }

    public Double getJumlahPinjaman() {
        return jumlahPinjaman;
    }

    public void setJumlahPinjaman(Double jumlahPinjaman) {
        this.jumlahPinjaman = jumlahPinjaman;
    }

    public Double getBunga() {
        return bunga;
    }

    public void setBunga(Double bunga) {
        this.bunga = bunga;
    }

    public Integer getLamaPinjaman() {
        return lamaPinjaman;
    }

    public void setLamaPinjaman(Integer lamaPinjaman) {
        this.lamaPinjaman = lamaPinjaman;
    }

    public Double getAngsuranPerbulan() {
        return angsuranPerbulan;
    }

    public void setAngsuranPerbulan(Double angsuranPerbulan) {
        this.angsuranPerbulan = angsuranPerbulan;
    }

    public Double getTotalPinjaman() {
        return totalPinjaman;
    }

    public void setTotalPinjaman(Double totalPinjaman) {
        this.totalPinjaman = totalPinjaman;
    }
}
