package one.digitalinnovation.folha.service;

public class RemuneracaoDev implements Remuneracao {
    @Override
    public double calcularTotal(double salario) {
        return salario + calcularBonus(salario);
    }

    @Override
    public double calcularBonus(double salario) {
        return salario * 0.2;
    }
}
