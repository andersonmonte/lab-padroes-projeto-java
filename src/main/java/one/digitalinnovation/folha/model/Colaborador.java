package one.digitalinnovation.folha.model;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.time.LocalDate;

@Getter
public class Colaborador {
    @NotNull
    private Long id;
    @NotNull
    private String nome;
    @NotNull
    private Cargo cargo;
    @NotNull
    private Double salario;
    private LocalDate dataNascimento;
    private String stack;

    private Colaborador(Builder builder) {
        this.id = builder.id;
        this.nome = builder.nome;
        this.cargo = builder.cargo;
        this.salario = builder.salario;
    }

    public static class Builder {
        private long id;
        private String nome;
        private Cargo cargo;
        private double salario;
        private LocalDate dataNascimento = null;
        private String stack = null;

        public Builder(long id, String nome, Cargo cargo, double salario) {
            this.id = id;
            this.nome = nome;
            this.cargo = cargo;
            this.salario = salario;
        }

        public Builder dataNascimento(LocalDate dataNascimento) {
            this.dataNascimento = dataNascimento;
            return this;
        }

        public Builder stack(String stack) {
            this.stack = stack;
            return this;
        }

        public Colaborador build() {
            return new Colaborador(this);
        }
    }
}
