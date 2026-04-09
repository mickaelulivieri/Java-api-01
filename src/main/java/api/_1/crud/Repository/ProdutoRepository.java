package api._1.crud.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import api._1.crud.entity.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
