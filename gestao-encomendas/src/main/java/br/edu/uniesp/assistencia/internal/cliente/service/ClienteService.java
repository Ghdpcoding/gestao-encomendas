package br.edu.uniesp.assistencia.internal.cliente.service;

import br.edu.uniesp.assistencia.internal.cliente.dto.*;
import br.edu.uniesp.assistencia.internal.cliente.entity.ClienteEntity;
import br.edu.uniesp.assistencia.internal.cliente.mapper.ClienteMapper;
import br.edu.uniesp.assistencia.internal.cliente.repository.ClienteRepository;
import br.edu.uniesp.assistencia.shared.exception.RecursoNaoEncontradoException;
import br.edu.uniesp.assistencia.shared.exception.RegraNegocioException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service @RequiredArgsConstructor
public class ClienteService {
    private final ClienteRepository repository;

    @Transactional
    public ClienteResumoResponse criar(CriarClienteRequest request) {
        return ClienteMapper.paraResumo(repository.save(ClienteMapper.paraEntidade(request)));
    }
    @Transactional(readOnly = true)
    public ClienteResumoResponse buscar(Long id) { return ClienteMapper.paraResumo(obter(id)); }
    @Transactional(readOnly = true)
    public Page<ClienteResumoResponse> listar(Pageable pageable) {
        return repository.findAll(pageable).map(ClienteMapper::paraResumo);
    }
    @Transactional
    public ClienteResumoResponse atualizar(Long id, AtualizarClienteRequest r) {
        ClienteEntity c = obter(id);
        if (!c.isAtivo()) throw new RegraNegocioException("Não é permitido editar um cliente inativo.");
        c.alterarDados(r.nome(), r.email(), r.telefone());
        return ClienteMapper.paraResumo(c);
    }
    @Transactional public void inativar(Long id) { obter(id).inativar(); }
    @Transactional public void ativar(Long id) { obter(id).ativar(); }
    @Transactional(readOnly = true)
    public ClienteEntity obter(Long id) {
        return repository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Cliente", id));
    }
}
