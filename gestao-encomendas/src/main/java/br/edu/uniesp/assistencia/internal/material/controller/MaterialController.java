package br.edu.uniesp.assistencia.internal.material.controller;

import br.edu.uniesp.assistencia.internal.material.dto.*;
import br.edu.uniesp.assistencia.internal.material.service.MaterialService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Endpoints REST para gestão de materiais e movimentações de estoque
@RestController
@RequestMapping("/materiais")
@RequiredArgsConstructor
public class MaterialController {

    private final MaterialService service;

    @PostMapping
    public ResponseEntity<MaterialResumoResponse> criar(@Valid @RequestBody CriarMaterialRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(r));
    }

    @GetMapping
    public Page<MaterialResumoResponse> listar(@PageableDefault(size = 10, sort = "nome") Pageable p) {
        return service.listar(p);
    }

    // Lista materiais ativos com estoque abaixo do mínimo configurado
    @GetMapping("/alertas")
    public List<MaterialResumoResponse> alertas() {
        return service.alertas();
    }

    @PatchMapping("/{id}")
    public MaterialResumoResponse atualizar(@PathVariable Long id, @Valid @RequestBody AtualizarMaterialRequest r) {
        return service.atualizar(id, r);
    }

    // Registra entrada ou saída de estoque para o material informado
    @PostMapping("/{id}/movimentacoes")
    public ResponseEntity<MovimentacaoResponse> movimentar(@PathVariable Long id, @Valid @RequestBody MovimentacaoRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.movimentar(id, r));
    }

    @GetMapping("/{id}/movimentacoes")
    public List<MovimentacaoResponse> historico(@PathVariable Long id) {
        return service.historico(id);
    }

    @PatchMapping("/{id}/inativar")
    public ResponseEntity<Void> inativar(@PathVariable Long id) {
        service.inativar(id);
        return ResponseEntity.noContent().build();
    }
}
