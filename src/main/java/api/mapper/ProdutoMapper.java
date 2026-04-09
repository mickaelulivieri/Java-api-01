package api.mapper;

import org.mapstruct.Mapper;

import api._1.crud.DTOs.ProdutoRequestDTO;
import api._1.crud.DTOs.ProdutoResponseDTO;
import api._1.crud.entity.Produto;


@Mapper(componentModel = "spring")
public interface ProdutoMapper {

    Produto toEntity(ProdutoRequestDTO dto);

    ProdutoResponseDTO toResponseDTO(Produto produto);

}