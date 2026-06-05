package CatracaVirtual.app;

import CatracaVirtual.excecoes.FuncionarioNaoEncontradoException;
import CatracaVirtual.model.Funcionario;
import CatracaVirtual.model.Gerente;
import CatracaVirtual.model.Operario;
import CatracaVirtual.service.SistemaCatraca;
import CatracaVirtual.threads.ContadorTurno;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SistemaCatraca sistema = new SistemaCatraca();

        Operario joao = new Operario("João", 1, 2500);
        Gerente maria = new Gerente("Maria", 2, 6000, "admin", "123", 1000);

        sistema.adicionarFuncionario(joao);
        sistema.adicionarFuncionario(maria);

        int opcao;

        do {

            System.out.println("===== CATRACA VIRTUAL =====");
            System.out.println("1 - Registrar Entrada");
            System.out.println("2 - Registrar Saída");
            System.out.println("3 - Consultar Funcionário");
            System.out.println("4 - Produzir Peças");
            System.out.println("5 - Login Gerente");
            System.out.println("6 - Sair");

            opcao = sc.nextInt();

            switch (opcao) {

                case 1:

                    try {

                        System.out.print("Digite o ID: ");
                        int idEntrada = sc.nextInt();

                        Funcionario funcionario = sistema.buscarFuncionario(idEntrada);
                        funcionario.registrarEntrada();

                        ContadorTurno contador = new ContadorTurno(funcionario);

                        Thread thread = new Thread(contador);

                        funcionario.setContadorTurno(contador);
                        funcionario.setThreadTurno(thread);

                        thread.start();

                    } catch (FuncionarioNaoEncontradoException e) {
                        System.out.println(e.getMessage());
                    }

                    break;

                case 2:
                    try {

                        System.out.print("Digite o ID: ");
                        int idSaida = sc.nextInt();

                        Funcionario funcionario = sistema.buscarFuncionario(idSaida);

                        funcionario.registrarSaida();

                        if (funcionario.getContadorTurno() != null) {
                            funcionario.getContadorTurno().parar();
                        }

                        System.out.println("Horas trabalhadas: " + funcionario.getHorasTrabalhadas());

                    } catch (FuncionarioNaoEncontradoException e) {
                        System.out.println(e.getMessage());
                    }

                    break;

                case 3:

                    System.out.println(joao.getNome() + " - " + joao.getHorasTrabalhadas() + " horas");
                    System.out.println(maria.getNome() + " - " + maria.getHorasTrabalhadas() + " horas");

                    break;

                case 4:

                    System.out.print("Quantidade de peças: ");

                    int qtd = sc.nextInt();
                    joao.produzir(qtd);

                    break;

                case 5:

                    System.out.print("Usuário: ");
                    String usuario = sc.next();

                    System.out.print("Senha: ");
                    String senha = sc.next();

                    if (maria.efetuarLogin(usuario, senha)) {

                        System.out.println("Login realizado com sucesso!");
                        sistema.mostrarFolhaPagamento();

                    } else {
                        System.out.println("Usuário ou senha inválidos.");
                    }

                    break;
            }

        } while (opcao != 6);

        sc.close();
    }
}
