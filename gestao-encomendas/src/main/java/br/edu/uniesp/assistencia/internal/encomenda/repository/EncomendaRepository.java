package br.edu.uniesp.assistencia.internal.encomenda.repository;
import br.edu.uniesp.assistencia.internal.encomenda.entity.EncomendaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EncomendaRepository extends JpaRepository<EncomendaEntity,Long> {}
