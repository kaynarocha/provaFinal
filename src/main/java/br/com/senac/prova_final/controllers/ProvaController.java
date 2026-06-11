package br.com.senac.prova_final.controllers;

import br.com.senac.prova_final.dtos.ProvaFiltroDto;
import br.com.senac.prova_final.dtos.ProvaRequestDto;
import br.com.senac.prova_final.entidades.Prova;
import br.com.senac.prova_final.service.ProvaService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/prova")
@CrossOrigin
public class ProvaController {
    private ProvaService provaService;

    public ProvaController(ProvaService provaService) {
        this.provaService = provaService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Prova>> listar(ProvaFiltroDto provaFiltroDto) {
        return ResponseEntity.ok(provaService.listar(provaFiltroDto));
    }

    @PostMapping("/criar")
    public ResponseEntity<Prova> criar(@RequestBody ProvaRequestDto prova) {
        try {
            return ResponseEntity.ok(provaService.criar(prova));
        } catch (RuntimeException e) {
            return ResponseEntity
                    .badRequest()
                    .body(null);
        } catch (Exception e) {
            return ResponseEntity
                    .internalServerError()
                    .body(null);
        }
    }

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<Prova> atualizar(@PathVariable Long id,
                                           @RequestBody ProvaRequestDto prova) {
        try {
            return ResponseEntity.ok(provaService.atualizar(id, prova));
        } catch (RuntimeException e) {
            return ResponseEntity
                    .badRequest()
                    .body(null);
        } catch (Exception e) {
            return ResponseEntity
                    .internalServerError()
                    .body(null);
        }
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Prova> deletar(@PathVariable Long id) {
        try {
            provaService.deletar(id);
            return ResponseEntity.ok(null);
        } catch (RuntimeException e) {
            return ResponseEntity
                    .badRequest()
                    .body(null);
        } catch (Exception e) {
            return  ResponseEntity
                    .internalServerError()
                    .body(null);
        }
    }
}