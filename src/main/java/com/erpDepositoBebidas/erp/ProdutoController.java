package com.erpDepositoBebidas.erp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
@CrossOrigin("*")

public class ProdutoController {

    @Autowired
    private ProdutoRepository repository;

    @GetMapping
    public List<Produto> listar(){
        return repository.findAll();
    }

    @PutMapping("/{id}")
    public Produto atualizar(@PathVariable Long id, @RequestBody java.util.Map<String, Object> campos) {
        return repository.findById(id).map(produto -> {
            // Verifica cada campo enviado no JSON dinâmico
            if (campos.containsKey("nome")) produto.setNome((String) campos.get("nome"));
            if (campos.containsKey("categoria")) produto.setCategoria((String) campos.get("categoria"));

            // Para números, precisamos de um cuidado extra com a conversão do JSON
            if (campos.containsKey("quantidade"))
                produto.setQuantidade(Integer.parseInt(campos.get("quantidade").toString()));

            if (campos.containsKey("preco_venda"))
                produto.setPreco_venda(Double.parseDouble(campos.get("preco_venda").toString()));

            if (campos.containsKey("preco_compra"))
                produto.setPreco_compra(Double.parseDouble(campos.get("preco_compra").toString()));

            return repository.save(produto);
        }).orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        repository.deleteById(id);
    }
}
