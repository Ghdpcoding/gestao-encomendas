package br.edu.uniesp.assistencia.internal.cliente.mapper;

import br.edu.uniesp.assistencia.internal.cliente.dto.ClienteResumoResponse;
import br.edu.uniesp.assistencia.internal.cliente.dto.CriarClienteRequest;
import br.edu.uniesp.assistencia.internal.cliente.entity.ClienteEntity;

public final class ClienteMapper {
    private ClienteMapper() {}
    public static ClienteEntity paraEntidade(CriarClienteRequest r) {
        return new ClienteEntity(r.nome(), r.email(), r.telefone());
    }
    public static ClienteResumoResponse paraResumo(ClienteEntity c) {
        return new ClienteResumoResponse(c.getId(), c.getNome(), c.getEmail(), c.getTelefone(), c.isAtivo());
    }
}
