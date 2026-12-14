package Exercicio_leitura_dados_funcionario;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import Exercicio_leitura_dados_funcionario.entities.Funcionario;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String path = "C:\\Users\\ranie\\Downloads\\Estudos\\Java_completo_programacao_orientada_a_objetos\\Exercicios\\09_programacao_lambdas_streams\\Exercicio_leitura_dados_funcionario\\dados.csv";
        
        Funcionario funcionario = new Funcionario();
        List<Funcionario> funcionarios = new ArrayList<>();
        try (BufferedReader bf = new BufferedReader(new FileReader(path))) {

            String linha;
            while ((linha = bf.readLine()) != null) {
                String[] dados = linha.split(",");

                funcionario = new Funcionario(dados[0],dados[1], Double.parseDouble(dados[2]));
                funcionarios.add(funcionario);
            }

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
        System.out.println("Salário: ");
        Double salario = Double.parseDouble(sc.nextLine());

        System.out.println("Email das pessoas que ganham mais que 2.000: ");
        funcionarios.stream().filter(f -> f.getSalario() > salario).map(f -> f.getEmail()).forEach(System.out::println);;

        System.out.println("Digite a inicial dos nomes que deseja somar o salário: ");
        String inicialNome = sc.nextLine().toUpperCase();

        Double somaSalarioInicialNome = funcionarios.stream().filter(f -> f.getNome().startsWith(inicialNome)).mapToDouble(f -> f.getSalario()).sum();
        System.out.println("Soma do salário das pessoas que começam com M: ");
        System.out.println(somaSalarioInicialNome);
    }
}
