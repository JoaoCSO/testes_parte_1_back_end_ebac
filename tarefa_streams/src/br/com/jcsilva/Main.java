package br.com.jcsilva;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<String> pessoas = new ArrayList<>();

        System.out.println("Digite nome-sexo separados por vírgula. Ex: Ana-f, João-m, Carla-f,");
        System.out.println("Digite 'fim' para encerrar:");

        while (true) {
            String entrada = sc.nextLine();

            if (entrada.equalsIgnoreCase("fim")) {
                break;
            }

            // Remove vírgulas e espaços extras
            String[] partes = entrada.split(",");

            for (String p : partes) {
                p = p.trim();
                if (!p.isEmpty()) {
                    pessoas.add(p);
                }
            }
        }

        // Criar lista só com mulheres usando expressão lambda
        List<String> mulheres = pessoas.stream()
                .filter(p -> p.endsWith("-f"))
                .toList();

        System.out.println("Mulheres encontradas:");
        mulheres.forEach(System.out::println);
    }

    public static List<String> filtrarMulheres(List<String> pessoas) {
        return pessoas.stream()
                .filter(p -> p.endsWith("-f"))
                .toList();
    }

}
