package com.erland.uts_soal_b.controller;

import com.erland.uts_soal_b.dto.TransaksiDTO;
import com.erland.uts_soal_b.model.Transaksi;
import com.erland.uts_soal_b.service.TransaksiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transaksi")
public class TransaksiController {

    @Autowired
    private TransaksiService transaksiService;

    @GetMapping
    public List<Transaksi> getAllTransaksi() {
        return transaksiService.getAllTransaksi();
    }

    @GetMapping("/{id}")
    public Transaksi getTransaksiById(@PathVariable Long id) {
        return transaksiService.getTransaksiById(id);
    }

    @PostMapping
    public Transaksi createTransaksi(@RequestBody TransaksiDTO dto) {
        return transaksiService.createTransaksi(dto);
    }

    @PutMapping("/{id}")
    public Transaksi updateTransaksi(@PathVariable Long id, @RequestBody TransaksiDTO dto) {
        return transaksiService.updateTransaksi(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteTransaksi(@PathVariable Long id) {
        transaksiService.deleteTransaksi(id);
    }
}
