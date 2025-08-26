package model;

import java.util.Objects;

import lombok.Data;

@Data

//Getter → cria automaticamente métodos getNome(), getCpf(), getEmail().

//Setter → cria automaticamente métodos setNome(...), setCpf(...), setEmail(...).

//ToString → gera um método toString() que imprime Cliente(nome=..., cpf=..., email=...).

//EqualsAndHashCode → gera comparação de objetos com base nos atributos (cpf no seu caso você pode sobrescrever se quiser).

//RequiredArgsConstructor (em combinação com final ou @NonNull) → gera construtor para atributos obrigatórios.


public class Cliente {
    private String nome;
    private String cpf;
    private String email;
}