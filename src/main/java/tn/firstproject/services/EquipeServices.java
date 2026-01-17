package tn.firstproject.services;

import org.springframework.stereotype.Component;
import tn.firstproject.entities.Equipe;
import tn.firstproject.repositories.IEquipeRepository;

@Component
public class EquipeServices {
    IEquipeRepository equipeRepository ;

    Equipe addEquipe(Equipe equipe) { return equipeRepository.save(equipe) ; }
}
