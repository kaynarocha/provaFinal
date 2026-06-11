package br.com.senac.prova_final.repositorio;

import br.com.senac.prova_final.entidades.Prova;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProvaRepositorio extends JpaRepository<Prova, Long> {
    List<Prova> findByTitulo(String titulo);
}
