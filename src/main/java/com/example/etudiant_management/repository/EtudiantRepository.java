package com.example.etudiant_management.repository;

import com.example.etudiant_management.entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.Collection;
import java.util.List;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

    List<Etudiant> findByNom(String nom);

    List<Etudiant> findByNomAndPrenom(String nom, String prenom);

    Etudiant findByEmail(String email);

    @Query("SELECT e FROM Etudiant e WHERE e.nom LIKE %:motCle% OR e.prenom LIKE %:motCle%")
    List<Etudiant> rechercherParMotCle(@Param("motCle") String motCle);

    @Query("SELECT YEAR(e.dateNaissance) as annee, COUNT(e) as nombre FROM Etudiant e GROUP BY YEAR(e.dateNaissance) ORDER BY annee")
    Collection<Object[]> compterParAnnee();

    boolean existsByEmail(String email);
}