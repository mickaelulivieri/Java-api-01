package api._1.crud.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import api._1.crud.DTOs.ProdutoResponseDTO;
import api._1.crud.Repository.ProdutoRepository;
import api._1.crud.entity.Produto;
import api.mapper.ProdutoMapper;

@Service
public class ProdutoService {

    // INJECAO DE DEPENDENCIA
    private final ProdutoRepository repository;
    private final ProdutoMapper mapper;


    
    public ProdutoService(ProdutoRepository repository, ProdutoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    // METODOS

    public List<ProdutoResponseDTO> getAll(){

        // pegar a lista de produtos do banco de dados
        List<Produto> produtos = repository.findAll();

        // criar a lista que o usuario vai receber
        List<ProdutoResponseDTO> response = new ArrayList<>();

        //transforma o produto manualmente
        for (Produto p : produtos) {
            ProdutoResponseDTO dto = mapper.toResponseDTO(p);
            response.add(dto);
        }

        return response;
    
    }

    public ProdutoResponseDTO getById(Long id){
        Produto produto = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        
        //se achar
        return mapper.toResponseDTO(produto);
    }
    
}