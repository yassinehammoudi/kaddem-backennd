package tn.firstproject.services;

import org.springframework.stereotype.Service;
import tn.firstproject.entities.Equipe;

import java.util.List;
@Service
public interface IEquipeService {
    List<Equipe> retrieveAllEquipes();
    Equipe addEquipe(Equipe e) ;
    Equipe updateEquipe (Equipe e);

    Equipe retrieveEquipe (Integer idEquipe);

    void faireEvoluerEquipes();
}
