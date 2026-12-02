package br.edu.uniesp.assistencia.internal.produto.mapper;
import br.edu.uniesp.assistencia.internal.produto.dto.*;
import br.edu.uniesp.assistencia.internal.produto.entity.ProdutoEntity;
public final class ProdutoMapper {
    private ProdutoMapper() {}
    public static ProdutoEntity paraEntidade(CriarProdutoRequest r) { return new ProdutoEntity(r.nome(), r.descricao(), r.precoBase()); }
    public static ProdutoResumoResponse paraResumo(ProdutoEntity p) { return new ProdutoResumoResponse(p.getId(), p.getNome(), p.getDescricao(), p.getPrecoBase(), p.isAtivo()); }
}
