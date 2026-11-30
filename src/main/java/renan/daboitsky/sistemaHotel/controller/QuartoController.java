package renan.daboitsky.sistemaHotel.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import renan.daboitsky.sistemaHotel.dto.quarto.QuartoRequest;
import renan.daboitsky.sistemaHotel.dto.quarto.QuartoResponse;
import renan.daboitsky.sistemaHotel.dto.quarto.QuartoUpdateRequest;
import renan.daboitsky.sistemaHotel.service.QuartoService;

import java.io.IOException;
import java.net.URI;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("sistemahotel/v1.0/quarto")
public class QuartoController {

    private final QuartoService service;

    public QuartoController(QuartoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<QuartoResponse>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/disponiveis")
    public ResponseEntity<List<QuartoResponse>> listarDisponiveis() {
        return ResponseEntity.ok(service.listarDisponiveis());
    }

    @GetMapping("/{id}")
    public ResponseEntity<QuartoResponse> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscar(id));
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<QuartoResponse> cadastrar(@RequestPart("quarto") QuartoRequest request, @RequestPart("imagens") List<MultipartFile> imagens) throws IOException {
        QuartoResponse quarto = service.cadastrar(request, imagens);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(quarto.id())
                .toUri();

        return ResponseEntity.created(uri).body(quarto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<QuartoResponse> atualizar(@PathVariable Long id, @RequestBody QuartoUpdateRequest request) {
        return ResponseEntity.ok(service.atualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/disponibilizar/{id}")
    public ResponseEntity<QuartoResponse> disponibilizar(@PathVariable Long id) {
        return ResponseEntity.ok(service.disponibilizar(id));
    }

    @PatchMapping("/ocupar/{id}")
    public ResponseEntity<QuartoResponse> ocupar(@PathVariable Long id) {
        return ResponseEntity.ok(service.ocupar(id));
    }

    @PatchMapping("/reservar/{id}")
    public ResponseEntity<QuartoResponse> reservar(@PathVariable Long id) {
        return ResponseEntity.ok(service.reservar(id));
    }

    @PatchMapping("/manutencao/{id}")
    public ResponseEntity<QuartoResponse> emManutencao(@PathVariable Long id) {
        return ResponseEntity.ok(service.emManutencao(id));
    }

    @PatchMapping("/limpeza/{id}")
    public ResponseEntity<QuartoResponse> emLimpeza(@PathVariable Long id) {
        return ResponseEntity.ok(service.emLimpeza(id));
    }
}
