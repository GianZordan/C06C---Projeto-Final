package CatracaVirtual.model;

import CatracaVirtual.threads.ContadorTurno;

import java.time.LocalDateTime;

public abstract class Funcionario {

    protected String nome;
    protected int id;
    protected double salarioBase;
    protected int horasTrabalhadas = 0;

    private Thread threadTurno;
    private ContadorTurno contadorTurno;

    protected LocalDateTime entrada;
    protected LocalDateTime saida;

    public Funcionario(String nome, int id, double salarioBase) {
        this.nome = nome;
        this.id = id;
        this.salarioBase = salarioBase;
    }

    public void registrarEntrada() {
        entrada = LocalDateTime.now();
        System.out.println(nome + " entrou na fábrica");
    }

    public void registrarSaida() {
        saida = LocalDateTime.now();
        System.out.println(nome + " saiu da fábrica");
    }

    public void adicionarHora() {
        horasTrabalhadas++;
    }

    public abstract double calcularSalario();

    public String getNome() {
        return nome;
    }

    public int getId() {
        return id;
    }

    public int getHorasTrabalhadas() {
        return horasTrabalhadas;
    }

    public Thread getThreadTurno() {
        return threadTurno;
    }

    public void setThreadTurno(Thread threadTurno) {
        this.threadTurno = threadTurno;
    }

    public ContadorTurno getContadorTurno() {
        return contadorTurno;
    }

    public void setContadorTurno(ContadorTurno contadorTurno) {
        this.contadorTurno = contadorTurno;
    }

}
