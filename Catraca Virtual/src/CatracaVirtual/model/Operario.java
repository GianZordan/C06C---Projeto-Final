package CatracaVirtual.model;

public class Operario extends Funcionario {

    private int pecasProduzidas;

    public Operario(String nome, int id, double salarioBase) {
        super(nome, id, salarioBase);
    }

    public void produzir(int quantidade) {
        pecasProduzidas += quantidade;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (0.5 * pecasProduzidas);
    }

    public int getPecasProduzidas() {
        return pecasProduzidas;
    }

}
