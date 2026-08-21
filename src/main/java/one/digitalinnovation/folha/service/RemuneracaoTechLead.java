package one.digitalinnovation.folha.service;

public class RemuneracaoTechLead implements Remuneracao {
    @Override
    public double calcularTotal(double salario) {
        return salario + calcularBonus(salario);
    }

    @Override
    public double calcularBonus(double salario) {
        return 2500;
    }
}
