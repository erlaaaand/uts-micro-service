package com.erland.uts_soal_b.service;

import com.erland.uts_soal_b.dto.TransaksiDTO;
import com.erland.uts_soal_b.model.Transaksi;
import com.erland.uts_soal_b.repository.TransaksiRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransaksiService {

    private final TransaksiRepository repository;

    public TransaksiService(TransaksiRepository repository) {
        this.repository = repository;
    }

    public List<Transaksi> getAllTransaksi() {
        return repository.findAll();
    }

    public Transaksi getTransaksiById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Transaksi createTransaksi(TransaksiDTO dto) {
        dto.hitungTransaksi();
        Transaksi t = new Transaksi();
        t.setNasabah(dto.nasabah);
        t.setJumlahPinjaman(dto.jumlahPinjaman);
        t.setBunga(dto.bunga);
        t.setLamaPinjaman(dto.lamaPinjaman);
        t.setAngsuranPerbulan(dto.angsuranPerbulan);
        t.setTotalPinjaman(dto.totalPinjaman);
        return repository.save(t);
    }

    public Transaksi updateTransaksi(Long id, TransaksiDTO dto) {
        Transaksi t = repository.findById(id).orElse(null);
        if (t != null) {
            dto.hitungTransaksi();
            t.setNasabah(dto.nasabah);
            t.setJumlahPinjaman(dto.jumlahPinjaman);
            t.setBunga(dto.bunga);
            t.setLamaPinjaman(dto.lamaPinjaman);
            t.setAngsuranPerbulan(dto.angsuranPerbulan);
            t.setTotalPinjaman(dto.totalPinjaman);
            repository.save(t);
        }
        return t;
    }

    public void deleteTransaksi(Long id) {
        repository.deleteById(id);
    }
}
