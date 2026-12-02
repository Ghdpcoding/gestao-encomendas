package br.edu.uniesp.assistencia.internal.material.service;
import br.edu.uniesp.assistencia.internal.material.dto.*;
import br.edu.uniesp.assistencia.internal.material.entity.*;
import br.edu.uniesp.assistencia.internal.material.mapper.MaterialMapper;
import br.edu.uniesp.assistencia.internal.material.repository.MaterialRepository;
import br.edu.uniesp.assistencia.shared.exception.RecursoNaoEncontradoException;
import br.edu.uniesp.assistencia.shared.exception.RegraNegocioException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service @RequiredArgsConstructor
public class MaterialService {
 private final MaterialRepository repository;
 @Transactional public MaterialResumoResponse criar(CriarMaterialRequest r){return MaterialMapper.paraResumo(repository.save(new MaterialEntity(r.nome(),r.unidadeMedida(),r.estoqueInicial(),r.estoqueMinimo())));}
 @Transactional(readOnly=true) public Page<MaterialResumoResponse> listar(Pageable p){return repository.findAll(p).map(MaterialMapper::paraResumo);}
 @Transactional(readOnly=true) public List<MaterialResumoResponse> alertas(){return repository.findByAtivoTrue().stream().filter(MaterialEntity::estaAbaixoDoMinimo).map(MaterialMapper::paraResumo).toList();}
 @Transactional public MaterialResumoResponse atualizar(Long id,AtualizarMaterialRequest r){MaterialEntity m=obter(id);m.alterarDados(r.nome(),r.unidadeMedida(),r.estoqueMinimo());return MaterialMapper.paraResumo(m);}
 @Transactional public MovimentacaoResponse movimentar(Long id,MovimentacaoRequest r){MaterialEntity m=obter(id);MovimentacaoEstoqueEntity mov=new MovimentacaoEstoqueEntity(r.tipo(),r.quantidade(),r.motivo());try{m.registrarMovimentacao(mov);}catch(IllegalArgumentException|IllegalStateException ex){throw new RegraNegocioException(ex.getMessage());}return MaterialMapper.paraMovimentacao(mov);}
 @Transactional(readOnly=true) public List<MovimentacaoResponse> historico(Long id){return obter(id).getMovimentacoes().stream().map(MaterialMapper::paraMovimentacao).toList();}
 @Transactional public void inativar(Long id){obter(id).inativar();}
 @Transactional(readOnly=true) public MaterialEntity obter(Long id){return repository.findById(id).orElseThrow(()->new RecursoNaoEncontradoException("Material",id));}
}
