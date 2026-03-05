package com.davi;

import java.util.Scanner;

public class App {

    // variáveis compartilhadas entre threads
    private static volatile boolean terminou = false;
    private static volatile ViaCepResponse resultado = null;
    private static volatile Exception erro = null;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Informe o CEP (somente números): ");
        String cep = sc.nextLine().replaceAll("\\D+", "");
        sc.close();

        // Thread que faz a busca
        Thread worker = new Thread(() -> {
            try {
                resultado = CepService.buscar(cep);
            } catch (Exception e) {
                erro = e;
            } finally {
                terminou = true;
            }
        });

        worker.start();

        // Animação de carregamento (na thread principal)
        String[] frames = {"|", "/", "-", "\\"};
        int i = 0;

        while (!terminou) {
            System.out.print("\rBuscando CEP " + cep + "... " + frames[i % frames.length]);
            i++;

            try {
                Thread.sleep(120);
            } catch (InterruptedException e) {
                // se interromper, apenas sai
                break;
            }
        }

        System.out.print("\r"); // volta o cursor pro começo da linha
        System.out.println("Busca finalizada.                ");

        // Mostrar resultado
        if (erro != null) {
            System.out.println("Erro ao consultar ViaCEP: " + erro.getMessage());
            return;
        }

        if (resultado == null || Boolean.TRUE.equals(resultado.erro)) {
            System.out.println("CEP não encontrado.");
            return;
        }

        System.out.println("Logradouro: " + resultado.logradouro);
        System.out.println("Bairro: " + resultado.bairro);
        System.out.println("Cidade: " + resultado.localidade + " - " + resultado.uf);
    }
}