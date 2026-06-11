package br.com.senac.prova_final.service;

import br.com.senac.prova_final.dtos.ProvaFiltroDto;
import br.com.senac.prova_final.dtos.ProvaRequestDto;
import br.com.senac.prova_final.entidades.Prova;
import br.com.senac.prova_final.repositorio.ProvaRepositorio;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
public class ProvaService {
    private ProvaRepositorio provaRepositorio;

    public ProvaService(ProvaRepositorio provaRepositorio) {
        this.provaRepositorio = provaRepositorio;
    }

    @GetMapping("/listar")
    public List<Prova> listar(ProvaFiltroDto provaFiltroDto) {
        if (provaFiltroDto.getTitulo() != null) {
            return provaRepositorio.findByTitulo(provaFiltroDto.getTitulo());
        }
        return provaRepositorio.findAll();
    }

    public Prova criar (ProvaRequestDto prova){
        Prova provaPersist = this.provaRequestDtoParaProva(prova);

        return provaRepositorio.save(provaPersist);
    }

    public Prova atualizar (Long id, ProvaRequestDto prova){
        if (provaRepositorio.existsById(id)) {
            Prova provaPersist = this.provaRequestDtoParaProva(prova);
            provaPersist.setId(id);
            return provaRepositorio.save(provaPersist);
        }
        throw new RuntimeException("Prova não encontrada.");
    }

    public void deletar (Long id) {
        if (provaRepositorio.existsById(id)) {
            provaRepositorio.deleteById(id);
        }
        throw new RuntimeException("Prova não encontrada.");
    }

    private Prova provaRequestDtoParaProva(ProvaRequestDto entrada) {
        Prova saida = new Prova();
        saida.setTitulo(entrada.getTitulo());
        saida.setMateria(entrada.getMateria());
        saida.setMateria(entrada.getMateria());

        return saida;
    }
}