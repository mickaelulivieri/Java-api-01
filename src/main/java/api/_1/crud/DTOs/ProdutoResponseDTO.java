package api._1.crud.DTOs;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProdutoResponseDTO(
    Long id,
    String nome,
    String descricao,
    BigDecimal preco,
    LocalDateTime dataCriacao
) {}
