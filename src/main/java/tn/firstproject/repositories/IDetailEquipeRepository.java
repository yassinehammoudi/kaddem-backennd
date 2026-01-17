package tn.firstproject.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import tn.firstproject.entities.DetailEquipe;

@Repository
public interface IDetailEquipeRepository extends CrudRepository<DetailEquipe,Integer> {
}
