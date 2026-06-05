package CatracaVirtual.model;

import CatracaVirtual.interfaces.Autenticavel;

public class Gerente extends Funcionario implements Autenticavel {

    private String usuario;
    private String senha;
    private double bonusCargo;

    public Gerente(String nome, int id, double salarioBase, String usuario, String senha, double bonusCargo) {
        super(nome, id, salarioBase);

        this.usuario = usuario;
        this.senha = senha;
        this.bonusCargo = bonusCargo;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + bonusCargo;
    }

    @Override
    public boolean efetuarLogin(String usuario, String senha) {
        return this.usuario.equals(usuario) && this.senha.equals(senha);
    }

}
