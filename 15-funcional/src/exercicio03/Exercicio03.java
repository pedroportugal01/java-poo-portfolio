
package exercicio03;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Exercicio03 {

    record Produto(String nome, double preco) {}

    public static void main(String[] args) {

        List<Produto> produtos = Arrays.asList(
                new Produto("Notebook", 3500.00),
                new Produto("Mouse", 80.00),
                new Produto("Teclado", 150.00),
                new Produto("Monitor", 1200.00),
                new Produto("Webcam", 250.00)
        );

        System.out.println("Produtos com desconto:");

        produtos.stream()
                .filter(produto -> produto.preco() > 100)
                .map(produto -> new Produto(
                        produto.nome(),
                        produto.preco() * 0.90
                ))
                .sorted(Comparator.comparingDouble(Produto::preco))
                .forEach(produto ->
                        System.out.printf(
                                "%s - R$ %.2f%n",
                                produto.nome(),
                                produto.preco()
                        )
                );
    }
}
