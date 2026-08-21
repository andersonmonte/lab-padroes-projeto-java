package one.digitalinnovation.folha.service;

import one.digitalinnovation.folha.controller.response.FolhaResponse;
import one.digitalinnovation.folha.model.BaseColaboradores;
import one.digitalinnovation.folha.model.Colaborador;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class FolhaService {
    public List<FolhaResponse> calcularFolha() {
        List<FolhaResponse> folhaResponse = new ArrayList<>();
        var listaColaboradores = BaseColaboradores.getInstancia().getLista();

        for (Colaborador colaborador : listaColaboradores) {
            Remuneracao remuneracao = switch (colaborador.getCargo()) {
                case DEV -> new RemuneracaoDev();
                case TECH_LEAD -> new RemuneracaoTechLead();
            };

            var salario = colaborador.getSalario();

            folhaResponse.add(
                    new FolhaResponse(
                            colaborador.getNome(),
                            colaborador.getCargo().toString(),
                            salario,
                            remuneracao.calcularBonus(salario),
                            remuneracao.calcularTotal(salario)
                    )
            );
        }

        return folhaResponse;
    }
}
