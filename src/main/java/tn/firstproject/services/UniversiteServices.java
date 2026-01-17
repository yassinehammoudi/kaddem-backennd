package tn.firstproject.services;

import org.springframework.stereotype.Component;
import tn.firstproject.entities.Universite;
import tn.firstproject.repositories.IUniversiteRepository;

@Component
public class UniversiteServices {
    IUniversiteRepository universiteRepository ;

    Universite addUniversite(Universite universite) { return universiteRepository.save(universite) ; }



}
