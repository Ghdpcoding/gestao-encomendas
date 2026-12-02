package br.edu.uniesp.assistencia.internal.produto.repository;
import br.edu.uniesp.assistencia.internal.produto.entity.ProdutoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProdutoRepository extends JpaRepository<ProdutoEntity, Long> {}
