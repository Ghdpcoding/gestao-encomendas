package br.edu.uniesp.assistencia.internal.produto.controller;
import br.edu.uniesp.assistencia.internal.produto.dto.*;
import br.edu.uniesp.assistencia.internal.produto.service.ProdutoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/produtos") @RequiredArgsConstructor
public class ProdutoController {
    private final ProdutoService service;
    @PostMapping public ResponseEntity<ProdutoResumoResponse> criar(@Valid @RequestBody CriarProdutoRequest r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(r)); }
    @GetMapping public Page<ProdutoResumoResponse> listar(@PageableDefault(size=10, sort="nome") Pageable p) { return service.listar(p); }
    @GetMapping("/{id}") public ProdutoResumoResponse buscar(@PathVariable Long id) { return service.buscar(id); }
    @PatchMapping("/{id}") public ProdutoResumoResponse atualizar(@PathVariable Long id,@Valid @RequestBody AtualizarProdutoRequest r) { return service.atualizar(id,r); }
    @PatchMapping("/{id}/inativar") public ResponseEntity<Void> inativar(@PathVariable Long id) { service.inativar(id); return ResponseEntity.noContent().build(); }
    @PatchMapping("/{id}/ativar") public ResponseEntity<Void> ativar(@PathVariable Long id) { service.ativar(id); return ResponseEntity.noContent().build(); }
}
