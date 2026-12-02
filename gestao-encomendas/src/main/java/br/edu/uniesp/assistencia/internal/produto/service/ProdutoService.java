package br.edu.uniesp.assistencia.internal.produto.service;
import br.edu.uniesp.assistencia.internal.produto.dto.*;
import br.edu.uniesp.assistencia.internal.produto.entity.ProdutoEntity;
import br.edu.uniesp.assistencia.internal.produto.mapper.ProdutoMapper;
import br.edu.uniesp.assistencia.internal.produto.repository.ProdutoRepository;
import br.edu.uniesp.assistencia.shared.exception.RecursoNaoEncontradoException;
import br.edu.uniesp.assistencia.shared.exception.RegraNegocioException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service @RequiredArgsConstructor
public class ProdutoService {
    private final ProdutoRepository repository;
    @Transactional public ProdutoResumoResponse criar(CriarProdutoRequest r) { return ProdutoMapper.paraResumo(repository.save(ProdutoMapper.paraEntidade(r))); }
    @Transactional(readOnly=true) public Page<ProdutoResumoResponse> listar(Pageable p) { return repository.findAll(p).map(ProdutoMapper::paraResumo); }
    @Transactional(readOnly=true) public ProdutoResumoResponse buscar(Long id) { return ProdutoMapper.paraResumo(obter(id)); }
    @Transactional public ProdutoResumoResponse atualizar(Long id, AtualizarProdutoRequest r) { ProdutoEntity p=obter(id); p.alterarDados(r.nome(),r.descricao(),r.precoBase()); return ProdutoMapper.paraResumo(p); }
    @Transactional public void inativar(Long id) { obter(id).inativar(); }
    @Transactional public void ativar(Long id) { obter(id).ativar(); }
    @Transactional(readOnly=true) public ProdutoEntity obter(Long id) { return repository.findById(id).orElseThrow(()->new RecursoNaoEncontradoException("Produto",id)); }
    @Transactional(readOnly=true) public ProdutoEntity obterAtivo(Long id) { ProdutoEntity p=obter(id); if(!p.isAtivo()) throw new RegraNegocioException("O produto "+id+" está inativo."); return p; }
}
