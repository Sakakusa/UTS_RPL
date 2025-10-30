/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.crudspring;

/**
 *
 * @author Nail
 */
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/mahasiswa")
public class MahasiswaController {

    @Autowired
    private MahasiswaRepository repo;

    // CREATE
    @PostMapping
    public Mahasiswa tambahMahasiswa(@RequestBody Mahasiswa mhs) {
        return repo.save(mhs);
    }

    // READ
    @GetMapping
    public List<Mahasiswa> getAllMahasiswa() {
        return repo.findAll();
    }

    // UPDATE
    @PutMapping("/{id}")
    public Mahasiswa updateMahasiswa(@PathVariable Long id, @RequestBody Mahasiswa dataBaru) {
        Mahasiswa mhs = repo.findById(id).orElseThrow();
        mhs.setNama(dataBaru.getNama());
        mhs.setJurusan(dataBaru.getJurusan());
        return repo.save(mhs);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteMahasiswa(@PathVariable Long id) {
        repo.deleteById(id);
        return "Data mahasiswa dengan ID " + id + " telah dihapus.";
    }
}
