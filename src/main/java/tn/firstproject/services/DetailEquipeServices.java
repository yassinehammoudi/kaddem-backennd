package tn.firstproject.services;

import org.springframework.stereotype.Component;
import tn.firstproject.entities.DetailEquipe;
import tn.firstproject.repositories.IDetailEquipeRepository;

@Component
public class DetailEquipeServices {
    IDetailEquipeRepository detailEquipeRepository ;

    DetailEquipe addDetailEquipe(DetailEquipe detailEquipe) { return detailEquipeRepository.save(detailEquipe) ; }
}
