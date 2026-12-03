package br.edu.uniesp.assistencia.internal.material.mapper;

import br.edu.uniesp.assistencia.internal.material.dto.*;
import br.edu.uniesp.assistencia.internal.material.entity.*;

// Conversor estático entre entidades de domínio e DTOs de resposta
public final class MaterialMapper {

    private MaterialMapper() {
    }

    public static MaterialResumoResponse paraResumo(MaterialEntity m) {
        return new MaterialResumoResponse(
                m.getId(),
                m.getNome(),
                m.getUnidadeMedida(),
                m.getEstoqueAtual(),
                m.getEstoqueMinimo(),
                m.estaAbaixoDoMinimo(),
                m.isAtivo()
        );
    }

    public static MovimentacaoResponse paraMovimentacao(MovimentacaoEstoqueEntity m) {
        return new MovimentacaoResponse(
                m.getId(),
                m.getTipo(),
                m.getQuantidade(),
                m.getMotivo(),
                m.getCriadoEm()
        );
    }
}
