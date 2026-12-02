package br.edu.uniesp.assistencia.internal.encomenda.service;
import br.edu.uniesp.assistencia.internal.cliente.entity.ClienteEntity;
import br.edu.uniesp.assistencia.internal.cliente.service.ClienteService;
import br.edu.uniesp.assistencia.internal.encomenda.dto.*;
import br.edu.uniesp.assistencia.internal.encomenda.entity.*;
import br.edu.uniesp.assistencia.internal.encomenda.mapper.EncomendaMapper;
import br.edu.uniesp.assistencia.internal.encomenda.repository.EncomendaRepository;
import br.edu.uniesp.assistencia.internal.produto.entity.ProdutoEntity;
import br.edu.uniesp.assistencia.internal.produto.service.ProdutoService;
import br.edu.uniesp.assistencia.shared.exception.RecursoNaoEncontradoException;
import br.edu.uniesp.assistencia.shared.exception.RegraNegocioException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service @RequiredArgsConstructor
public class EncomendaService {
 private final EncomendaRepository repository;
 private final ClienteService clienteService;
 private final ProdutoService produtoService;
 @Transactional public EncomendaDetalheResponse criar(CriarEncomendaRequest r){
  ClienteEntity cliente=clienteService.obter(r.clienteId());
  if(!cliente.isAtivo()) throw new RegraNegocioException("Não é possível criar encomenda para cliente inativo.");
  EncomendaEntity e=new EncomendaEntity(cliente,r.prazoEntrega(),r.observacao());
  for(ItemEncomendaRequest item:r.itens()){
   ProdutoEntity produto=produtoService.obterAtivo(item.produtoId());
   e.adicionarItem(new ItemEncomendaEntity(produto,item.quantidade(),item.especificacaoPersonalizacao(),item.precoUnitario()));
  }
  return EncomendaMapper.paraDetalhe(repository.save(e));
 }
 @Transactional(readOnly=true) public Page<EncomendaResumoResponse> listar(Pageable p){return repository.findAll(p).map(EncomendaMapper::paraResumo);}
 @Transactional(readOnly=true) public EncomendaDetalheResponse buscar(Long id){return EncomendaMapper.paraDetalhe(obter(id));}
 @Transactional public EncomendaDetalheResponse atualizar(Long id,AtualizarEncomendaRequest r){EncomendaEntity e=obter(id);e.atualizarPrazoEObservacao(r.prazoEntrega(),r.observacao());return EncomendaMapper.paraDetalhe(e);}
 @Transactional public EncomendaResumoResponse alterarStatus(Long id,AlterarStatusRequest r){EncomendaEntity e=obter(id);e.alterarStatus(r.status(),r.observacao());return EncomendaMapper.paraResumo(e);}
 @Transactional public PagamentoResponse registrarPagamento(Long id,RegistrarPagamentoRequest r){EncomendaEntity e=obter(id);PagamentoEntity p=new PagamentoEntity(r.valor(),r.formaPagamento(),r.observacao());e.adicionarPagamento(p);return EncomendaMapper.paraPagamento(p);}
 @Transactional(readOnly=true) public List<PagamentoResponse> listarPagamentos(Long id){return obter(id).getPagamentos().stream().map(EncomendaMapper::paraPagamento).toList();}
 @Transactional(readOnly=true) public List<HistoricoStatusResponse> historico(Long id){return obter(id).getHistorico().stream().map(EncomendaMapper::paraHistorico).toList();}
 @Transactional(readOnly=true) public EncomendaEntity obter(Long id){return repository.findById(id).orElseThrow(()->new RecursoNaoEncontradoException("Encomenda",id));}
}
