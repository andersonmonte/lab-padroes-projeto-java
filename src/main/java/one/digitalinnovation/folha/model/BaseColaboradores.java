package one.digitalinnovation.folha.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BaseColaboradores {
    private static BaseColaboradores instancia;

    private List<Colaborador> lista;

    private BaseColaboradores() {
        this.lista = new ArrayList<>();

        lista.add(new Colaborador.Builder(1, "Anselmo", Cargo.DEV,2000.00)
                .dataNascimento(LocalDate.of(1997, 3, 18))
                .stack("Java e Python").build());

        lista.add(new Colaborador.Builder(2, "Lisa", Cargo.TECH_LEAD,3700.00)
                .stack("C#, Terraform e Docker")
                .build());

        lista.add(new Colaborador.Builder(3, "Kevin", Cargo.DEV,2500.00)
                .dataNascimento(LocalDate.of(1993, 6, 19))
                .build());

        lista.add(new Colaborador.Builder(4, "Tommy", Cargo.TECH_LEAD,3500.00)
                .build());

        lista.add(new Colaborador.Builder(5, "Sarah", Cargo.DEV,3000.00)
                .dataNascimento(LocalDate.of(1991, 9, 5))
                .stack("Kotlin, Kubernetes e Kafka").build());
    }

    public static BaseColaboradores getInstancia() {
        if (instancia == null) {
            instancia = new BaseColaboradores();
        }
        return instancia;
    }

    public List<Colaborador> getLista() {
        return lista;
    }
}
