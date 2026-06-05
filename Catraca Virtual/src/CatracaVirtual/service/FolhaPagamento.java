package CatracaVirtual.service;

import CatracaVirtual.model.Funcionario;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class FolhaPagamento {

    public static void gerar(List<Funcionario> funcionarios) {

        double total = 0;

        try {

            FileWriter writer = new FileWriter("folha_pagamento.txt");

            for (Funcionario f : funcionarios) {

                double salario = f.calcularSalario();

                writer.write(f.getNome() + " -> R$ " + salario + "\n");

                total += salario;
            }

            writer.write("\nTotal da folha: R$ " + total);

            writer.close();

            System.out.println("Folha gerada com sucesso.");

        } catch (IOException e) {

            System.out.println("Erro ao gerar arquivo.");
        }
    }
}
