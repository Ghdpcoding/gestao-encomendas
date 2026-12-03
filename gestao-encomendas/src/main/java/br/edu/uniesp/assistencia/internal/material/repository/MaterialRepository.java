package br.edu.uniesp.assistencia.internal.material.repository;

import br.edu.uniesp.assistencia.internal.material.entity.MaterialEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MaterialRepository extends JpaRepository<MaterialEntity, Long> {

    List<MaterialEntity> findByAtivoTrue();
}
