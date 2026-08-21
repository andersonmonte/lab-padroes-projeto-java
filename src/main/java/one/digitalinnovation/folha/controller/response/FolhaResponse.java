package one.digitalinnovation.folha.controller.response;

import lombok.Getter;

@Getter
public class FolhaResponse {
    String nome;
    String cargo;
    double salario;
    double bonus;
    double remuneracaoTotal;

    public FolhaResponse(String nome, String cargo, double salario, double bonus, double remuneracaoTotal) {
        this.nome = nome;
        this.cargo = cargo;
        this.salario = salario;
        this.bonus = bonus;
        this.remuneracaoTotal = remuneracaoTotal;
    }
}
