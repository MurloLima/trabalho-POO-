package model;

import java.util.Objects;
import lombok.Data;

@Data
public class Produto {
    private String nome;
    private double preco;
    private int estoque;

    public void reduzirEstoque(int quantidade) {
        if (quantidade <= estoque) {
            estoque -= quantidade;
        }
    }
}