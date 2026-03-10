package com.example.etudiant_management.service;

import com.example.etudiant_management.entity.Etudiant;
import com.example.etudiant_management.repository.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EtudiantService {

    @Autowired
    private EtudiantRepository etudiantRepository;

    public Etudiant saveEtudiant(Etudiant etudiant) {

        if (etudiant.getId() == null && etudiantRepository.existsByEmail(etudiant.getEmail())) {
            throw new RuntimeException("Un étudiant avec cet email existe déjà !");
        }
        return etudiantRepository.save(etudiant);
    }

    public List<Etudiant> getAllEtudiants() {
        return etudiantRepository.findAll();
    }

    public Etudiant getEtudiantById(Long id) {
        Optional<Etudiant> optionalEtudiant = etudiantRepository.findById(id);
        return optionalEtudiant.orElse(null);
    }

    public boolean deleteEtudiant(Long id) {
        if (etudiantRepository.existsById(id)) {
            etudiantRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Etudiant> rechercherEtudiants(String motCle) {
        return etudiantRepository.rechercherParMotCle(motCle);
    }

    public long compterEtudiants() {
        return etudiantRepository.count();
    }

    public Collection<Object[]> compterParAnnee() {
        return etudiantRepository.compterParAnnee();
    }

    public List<Etudiant> findByNom(String nom) {
        return etudiantRepository.findByNom(nom);
    }
    public Etudiant findByEmail(String email) {
        return etudiantRepository.findByEmail(email);
    }
}
