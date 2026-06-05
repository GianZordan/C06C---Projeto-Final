package CatracaVirtual.service;

import CatracaVirtual.excecoes.FuncionarioNaoEncontradoException;
import CatracaVirtual.model.Funcionario;
import CatracaVirtual.model.Gerente;
import CatracaVirtual.model.Operario;

import java.util.ArrayList;
import java.util.List;

public class SistemaCatraca {

    private List<Funcionario> funcionarios;

    public SistemaCatraca() {
        funcionarios = new ArrayList<>();
    }

    public void adicionarFuncionario(Funcionario f) {
        funcionarios.add(f);
    }

    public void mostrarFolhaPagamento() {

        System.out.println("\n===== FOLHA DE PAGAMENTO =====");

        for (Funcionario f : funcionarios) {

            if (f instanceof Operario op) {

                System.out.println("\nOperário: " + op.getNome() + "\nPeças produzidas: " + op.getPecasProduzidas() + "\nSalário final: R$ " + String.format("%.2f", op.calcularSalario()));

            } else if (f instanceof Gerente g) {

                System.out.println("\nGerente: " + g.getNome() + "\nSalário final: R$ " + String.format("%.2f", g.calcularSalario()));
            }
        }
    }

    public Funcionario buscarFuncionario(int id) throws FuncionarioNaoEncontradoException {

        for (Funcionario f : funcionarios) {

            if (f.getId() == id) {
                return f;
            }
        }

        throw new FuncionarioNaoEncontradoException("Funcionário não encontrado.");
    }
}
