package tn.firstproject.services;

import org.springframework.stereotype.Component;
import tn.firstproject.entities.Departement;
import tn.firstproject.repositories.IDepartementRepository;

@Component
public class DepartementServices {
    IDepartementRepository departementRepository ;

    Departement addDepartement(Departement departement) { return departementRepository.save(departement) ; }
}
