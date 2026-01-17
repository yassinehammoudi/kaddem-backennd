package tn.firstproject.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.firstproject.entities.Equipe;
import tn.firstproject.services.IDetailEquipeService;
import tn.firstproject.services.IEquipeService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/equipe")
public class EquipeRestController {
    private final IEquipeService iEquipeService;
    private final IDetailEquipeService iDetailEquipeService;


    @GetMapping("/all")
    @ResponseBody
    public List<Equipe> getAllEquipes(){
        return  iEquipeService.retrieveAllEquipes();
    }
    @PostMapping("/add")
    public Equipe addEquipe(@RequestBody Equipe equipe){
        iDetailEquipeService.addDetailEquipe(equipe.getDetailEquipe());
        return  iEquipeService.addEquipe(equipe);

    }
    @PutMapping("/update")
    public Equipe updateEquipe(@RequestBody Equipe equipe){
        iDetailEquipeService.updateDetailEquipe(equipe.getDetailEquipe());
        return iEquipeService.updateEquipe(equipe);
    }
    @GetMapping("/get/{id-equipe}")
    public Equipe getById(@PathVariable("id-equipe") Integer id){
        return iEquipeService.retrieveEquipe(id);
    }

}
