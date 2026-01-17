package tn.firstproject.services;

import org.springframework.stereotype.Service;
import tn.firstproject.entities.Departement;
import tn.firstproject.entities.Universite;

import java.util.*;

@Service
public interface IUniversiteService {
    List<Universite> retrieveAllUniversites();
    Universite addUniversite(Universite u) ;
    Universite updateUniversite (Universite u);
    Universite retrieveUniversite (Integer idUniversite);

    void assignUniversiteToDepartement(Integer idUniv, Integer idDepart);
    List<Departement> retrieveDepartementsByUniversite(Integer idUniversite);

    Universite addUniversiteWithDepartement(Universite universite, Set<Departement> departements);

}
