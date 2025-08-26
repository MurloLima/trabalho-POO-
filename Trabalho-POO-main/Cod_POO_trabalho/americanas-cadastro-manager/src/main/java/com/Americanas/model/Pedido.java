package model;

import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
public class Pedido {
    private Cliente cliente;
    private List<Produto> produtos = new ArrayList<>();
    private double valorTotal = 0.0;

    public void adicionarProduto(Produto produto) {
        if (produto.getEstoque() > 0) {
            produtos.add(produto);
            valorTotal += produto.getPreco();
            produto.reduzirEstoque(1);
        } else {
            System.out.println("⚠ Produto sem estoque: " + produto.getNome());
        }
    }
}
