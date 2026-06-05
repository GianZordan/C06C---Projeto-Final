package CatracaVirtual.threads;

import CatracaVirtual.model.Funcionario;

public class ContadorTurno implements Runnable {

    private Funcionario funcionario;
    private boolean trabalhando = true;

    public ContadorTurno(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public void parar() {
        trabalhando = false;
    }

    @Override
    public void run() {

        try {

            while (trabalhando) {

                Thread.sleep(2000);

                funcionario.adicionarHora();

                System.out.println(funcionario.getNome() + " -> " + funcionario.getHorasTrabalhadas() + " horas");
            }

        } catch (InterruptedException e) {

            System.out.println("Turno encerrado.");
        }
    }
}
