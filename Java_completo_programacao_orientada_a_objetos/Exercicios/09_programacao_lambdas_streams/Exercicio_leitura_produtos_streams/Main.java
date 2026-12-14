package Exercicio_leitura_produtos_streams;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

import Exercicio_leitura_produtos_streams.entities.Produto;

public class Main {
    void main(String[] args) {
        String caminho = "C:\\Users\\ranie\\Downloads\\Estudos\\Java_completo_programacao_orientada_a_objetos\\Exercicios\\09_programacao_funcionao_expressao_lambda.java\\produtos.csv";

        List<Produto> produtos = new ArrayList<>();
        try (BufferedReader bf = new BufferedReader(new FileReader(caminho))) {

            String linha;
            while ((linha = bf.readLine()) != null) {

                String[] partes = linha.split(",");
                produtos.add(new Produto(partes[0], Double.parseDouble(partes[1])));

            }

        } catch (Exception e) {
            System.out.println("Erro : " + e.getMessage());
        }

        double media = produtos.stream()
                .filter(p -> p.getPreco() > 0.0)
                .mapToDouble(Produto::getPreco)
                .average()
                .orElse(0.0);
        System.out.println("Preço médio: " + media);

        List<String> nomeProdutosInferioresMedia = produtos.stream().filter(p -> p.getPreco() < media)
                .sorted(Comparator.comparing(Produto::getNome).reversed())
                .map(p -> "Produto: " + p.getNome())
                .toList();
        System.out.println(nomeProdutosInferioresMedia.toString());
    }
}
