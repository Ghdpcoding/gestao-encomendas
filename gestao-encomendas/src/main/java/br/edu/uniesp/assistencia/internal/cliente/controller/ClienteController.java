package br.edu.uniesp.assistencia.internal.cliente.controller;

import br.edu.uniesp.assistencia.internal.cliente.dto.*;
import br.edu.uniesp.assistencia.internal.cliente.service.ClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/clientes") @RequiredArgsConstructor
public class ClienteController {
    private final ClienteService service;
    @PostMapping public ResponseEntity<ClienteResumoResponse> criar(@Valid @RequestBody CriarClienteRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(r));
    }
    @GetMapping public Page<ClienteResumoResponse> listar(@PageableDefault(size = 10, sort = "nome") Pageable p) { return service.listar(p); }
    @GetMapping("/{id}") public ClienteResumoResponse buscar(@PathVariable Long id) { return service.buscar(id); }
    @PatchMapping("/{id}") public ClienteResumoResponse atualizar(@PathVariable Long id, @Valid @RequestBody AtualizarClienteRequest r) { return service.atualizar(id, r); }
    @PatchMapping("/{id}/inativar") public ResponseEntity<Void> inativar(@PathVariable Long id) { service.inativar(id); return ResponseEntity.noContent().build(); }
    @PatchMapping("/{id}/ativar") public ResponseEntity<Void> ativar(@PathVariable Long id) { service.ativar(id); return ResponseEntity.noContent().build(); }
}
