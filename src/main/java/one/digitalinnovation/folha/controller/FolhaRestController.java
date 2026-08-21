package one.digitalinnovation.folha.controller;

import one.digitalinnovation.folha.controller.response.FolhaResponse;
import one.digitalinnovation.folha.service.FolhaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("folha")
public class FolhaRestController {

    private final FolhaService folhaService;

    public FolhaRestController(FolhaService folhaService) {
        this.folhaService = folhaService;
    }

    @GetMapping
    public ResponseEntity<Iterable<FolhaResponse>> gerarFolha() {
        return ResponseEntity.ok(folhaService.calcularFolha());
    }
}
