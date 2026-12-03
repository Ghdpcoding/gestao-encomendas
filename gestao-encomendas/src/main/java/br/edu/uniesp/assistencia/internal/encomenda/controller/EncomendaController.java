package br.edu.uniesp.assistencia.internal.encomenda.controller;
import br.edu.uniesp.assistencia.internal.encomenda.dto.*;
import br.edu.uniesp.assistencia.internal.encomenda.service.EncomendaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;
// modulo de encomendas e itens
@RestController @RequestMapping("/encomendas") @RequiredArgsConstructor
public class EncomendaController {
 private final EncomendaService service;
 @PostMapping public ResponseEntity<EncomendaDetalheResponse> criar(@Valid @RequestBody CriarEncomendaRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(r));}
 @GetMapping public Page<EncomendaResumoResponse> listar(@PageableDefault(size=10,sort="criadaEm",direction=Sort.Direction.DESC) Pageable p){return service.listar(p);}
 @GetMapping("/{id}") public EncomendaDetalheResponse buscar(@PathVariable Long id){return service.buscar(id);}
 @PatchMapping("/{id}") public EncomendaDetalheResponse atualizar(@PathVariable Long id,@Valid @RequestBody AtualizarEncomendaRequest r){return service.atualizar(id,r);}
 @PatchMapping("/{id}/status") public EncomendaResumoResponse alterarStatus(@PathVariable Long id,@Valid @RequestBody AlterarStatusRequest r){return service.alterarStatus(id,r);}
 @PostMapping("/{id}/pagamentos") public ResponseEntity<PagamentoResponse> pagamento(@PathVariable Long id,@Valid @RequestBody RegistrarPagamentoRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.registrarPagamento(id,r));}
 @GetMapping("/{id}/pagamentos") public List<PagamentoResponse> pagamentos(@PathVariable Long id){return service.listarPagamentos(id);}
 @GetMapping("/{id}/historico") public List<HistoricoStatusResponse> historico(@PathVariable Long id){return service.historico(id);}
}
