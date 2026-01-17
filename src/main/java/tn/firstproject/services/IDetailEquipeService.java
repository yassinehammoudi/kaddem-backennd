package tn.firstproject.services;

import org.springframework.stereotype.Service;
import tn.firstproject.entities.DetailEquipe;

@Service
public interface IDetailEquipeService {
    DetailEquipe addDetailEquipe(DetailEquipe detailEquipe) ;

    DetailEquipe updateDetailEquipe(DetailEquipe detailEquipe);

    void removeDetailEquipe(Integer idDetailEquipe) ;
}
