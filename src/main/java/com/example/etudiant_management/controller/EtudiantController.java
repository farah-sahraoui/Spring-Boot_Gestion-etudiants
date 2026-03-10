package com.example.etudiant_management.controller;

import com.example.etudiant_management.entity.Etudiant;
import com.example.etudiant_management.service.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
@CrossOrigin(origins = "*")
public class EtudiantController {

    @Autowired
    private EtudiantService etudiantService;

    @GetMapping
    public ResponseEntity<List<Etudiant>> getAllEtudiants() {
        List<Etudiant> etudiants = etudiantService.getAllEtudiants();
        return new ResponseEntity<>(etudiants, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Etudiant> getEtudiantById(@PathVariable Long id) {
        Etudiant etudiant = etudiantService.getEtudiantById(id);
        if (etudiant != null) {
            return new ResponseEntity<>(etudiant, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<Etudiant> createEtudiant(@RequestBody Etudiant etudiant) {
        try {
            Etudiant newEtudiant = etudiantService.saveEtudiant(etudiant);
            return new ResponseEntity<>(newEtudiant, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Etudiant> updateEtudiant(@PathVariable Long id, @RequestBody Etudiant etudiant) {
        Etudiant existingEtudiant = etudiantService.getEtudiantById(id);
        if (existingEtudiant != null) {
            etudiant.setId(id);
            Etudiant updatedEtudiant = etudiantService.saveEtudiant(etudiant);
            return new ResponseEntity<>(updatedEtudiant, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEtudiant(@PathVariable Long id) {
        boolean deleted = etudiantService.deleteEtudiant(id);
        if (deleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping("/count")
    public ResponseEntity<Long> countEtudiants() {
        long count = etudiantService.compterEtudiants();
        return new ResponseEntity<>(count, HttpStatus.OK);
    }

    @GetMapping("/recherche")
    public ResponseEntity<List<Etudiant>> rechercherEtudiants(@RequestParam String motCle) {
        List<Etudiant> etudiants = etudiantService.rechercherEtudiants(motCle);
        return new ResponseEntity<>(etudiants, HttpStatus.OK);
    }

    @GetMapping("/statistiques/par-annee")
    public ResponseEntity<Collection<Object[]>> getStatistiquesParAnnee() {
        Collection<Object[]> stats = etudiantService.compterParAnnee();
        return new ResponseEntity<>(stats, HttpStatus.OK);
    }

    @GetMapping("/recherche/nom/{nom}")
    public ResponseEntity<List<Etudiant>> getEtudiantsByNom(@PathVariable String nom) {
        List<Etudiant> etudiants = etudiantService.findByNom(nom);
        return new ResponseEntity<>(etudiants, HttpStatus.OK);
    }
}
