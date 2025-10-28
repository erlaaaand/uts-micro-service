package com.erland.uts_soal_b.repository;

import com.erland.uts_soal_b.model.Transaksi;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransaksiRepository extends JpaRepository<Transaksi, Long> {
}
