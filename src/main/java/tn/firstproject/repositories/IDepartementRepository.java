package tn.firstproject.repositories;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import tn.firstproject.entities.Departement;

@Repository
public interface IDepartementRepository extends CrudRepository<Departement, Integer> {

}
