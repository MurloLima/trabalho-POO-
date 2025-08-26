📦 Cliente.java
1. Declaração da classe e atributos
public class Cliente {
    private String nome;
    private String cpf;
    private String email;


Define uma classe Cliente com 3 informações principais: nome, cpf e email.

private significa que esses atributos não podem ser acessados diretamente fora da classe, garantindo encapsulamento.

2. Construtor
public Cliente(String nome, String cpf, String email) {
    this.nome = nome;
    this.cpf = cpf;
    this.email = email;
}


Permite criar um novo cliente passando nome, CPF e email como parâmetros.

this.nome se refere ao atributo da classe, enquanto nome é o parâmetro recebido.

3. Getters e Setters
public String getNome() { return nome; }
public void setNome(String nome) { this.nome = nome; }


Getters: permitem ler o valor de um atributo.

Setters: permitem modificar o valor de um atributo.

Esse é o mecanismo padrão de encapsulamento em Java.

4. toString()
@Override
public String toString() {
    return "Cliente {" + "Nome='" + nome + '\'' + ", CPF='" + cpf + '\'' + ", Email='" + email + '\'' + '}';
}


Sobrescreve o método toString() da classe Object.

Serve para exibir o cliente em formato legível quando usamos System.out.println(cliente).

5. equals() e hashCode()
@Override
public boolean equals(Object o) { ... }
@Override
public int hashCode() { ... }


equals() verifica se dois clientes são iguais, comparando o CPF.

hashCode() é usado em estruturas de dados (como HashMap) para identificar objetos de forma consistente.

📦 Produto.java

Muito parecido com Cliente, mas representa produtos.

1. Atributos
private String nome;
private double preco;
private int estoque;


nome → nome do produto.

preco → preço unitário.

estoque → quantidade disponível em estoque.

2. reduzirEstoque()
public void reduzirEstoque(int quantidade) {
    if (quantidade <= estoque) {
        estoque -= quantidade;
    }
}


Diminui a quantidade de produtos em estoque quando um pedido é feito.

Evita que o estoque fique negativo.

3. toString(), equals(), hashCode()

Igual ao Cliente, mas equals() compara pelo nome do produto.

📦 Pedido.java

Representa um pedido feito por um cliente, contendo vários produtos.

1. Atributos
private Cliente cliente;
private List<Produto> produtos;
private double valorTotal;


cliente → cliente que fez o pedido.

produtos → lista de produtos adicionados ao pedido.

valorTotal → soma dos preços dos produtos do pedido.

2. Construtor
public Pedido(Cliente cliente) {
    this.cliente = cliente;
    this.produtos = new ArrayList<>();
    this.valorTotal = 0.0;
}


Inicializa o pedido com o cliente e uma lista vazia de produtos.

3. adicionarProduto()
public void adicionarProduto(Produto produto) {
    if (produto.getEstoque() > 0) {
        produtos.add(produto);
        valorTotal += produto.getPreco();
        produto.reduzirEstoque(1);
    } else {
        System.out.println("⚠ Produto sem estoque: " + produto.getNome());
    }
}


Adiciona um produto ao pedido se houver estoque.

Atualiza o valor total e diminui o estoque do produto.

4. toString()

Exibe informações do pedido, cliente e produtos.

📦 Validacoes.java

Classe de utilidades para validar entradas do usuário.

1. validarString()

Garante que o usuário digitou algo diferente de vazio.

2. validarDouble()

Garante que o usuário digitou um número decimal válido e maior que o mínimo definido.

3. validarInteiro()

Garante que o usuário digitou um número inteiro dentro de um intervalo permitido.

4. validarCPF() e validarEmail()

Checa se o CPF tem 11 dígitos e se o email contém @.

📦 Main.java

Classe principal, onde o sistema roda e o usuário interage.

1. Listas e Scanner
private static List<Cliente> clientes = new ArrayList<>();
private static Scanner scanner = new Scanner(System.in);


Armazena todos os clientes, produtos e pedidos em memória.

Scanner lê entradas do usuário no terminal.

2. Menu principal

do { ... } while (opcao != 0) → mantém o menu ativo até o usuário digitar 0.

switch(opcao) → chama métodos correspondentes à escolha do usuário.

3. Métodos privados

cadastrarCliente() → pede informações e adiciona cliente à lista.

listarClientes() → exibe todos os clientes.

removerCliente() → remove cliente pelo índice.

cadastrarProduto() → cadastra produto na lista.

listarProdutos() → exibe produtos cadastrados.

criarPedido() → cria pedido para um cliente, adicionando produtos.

listarPedidos() → exibe todos os pedidos realizados.