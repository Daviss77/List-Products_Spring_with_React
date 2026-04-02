package com.davStudyDouva.crudBasicStudy.entitys.repository;

import com.davStudyDouva.crudBasicStudy.entitys.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
