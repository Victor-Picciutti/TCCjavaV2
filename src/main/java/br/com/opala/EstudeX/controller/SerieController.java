package br.com.opala.EstudeX.controller;

import br.com.opala.EstudeX.entity.Serie;
import br.com.opala.EstudeX.repository.SerieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/Serie")
public class SerieController
{
    @Autowired
    private SerieRepository repository;

    @GetMapping
    public List<Serie> listar()
    {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Serie> buscarPorId(@PathVariable("id") Integer id)
    {
        var serie = repository.findById(id);
        if(serie.isPresent())
            return serie;
        return null;
    }

    @PostMapping
    public Serie cadastrar(@RequestBody Serie aluno)
    {
        return repository.save(aluno);
    }

    @PutMapping("/{id}")
    public Serie alterar(@RequestBody Serie serie, @PathVariable Integer id)
    {
        if(id == serie.getId() && buscarPorId(id).isPresent())
        {
            return repository.save(serie);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Integer id)
    {
        var serie = buscarPorId(id);
        if(serie.isPresent())
        {
            repository.deleteById(id);
        }
    }
}
