package renan.daboitsky.sistemaHotel.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;
import renan.daboitsky.sistemaHotel.dto.quarto.QuartoRequest;
import renan.daboitsky.sistemaHotel.dto.quarto.QuartoResponse;
import renan.daboitsky.sistemaHotel.dto.quarto.QuartoUpdateRequest;
import renan.daboitsky.sistemaHotel.enums.StatusQuarto;
import renan.daboitsky.sistemaHotel.mapper.QuartoMapper;
import renan.daboitsky.sistemaHotel.model.Imagem;
import renan.daboitsky.sistemaHotel.model.Quarto;
import renan.daboitsky.sistemaHotel.repository.QuartoRepository;

import java.io.IOException;
import java.util.List;

@Service
public class QuartoService {

    private final QuartoRepository repository;
    private final QuartoMapper mapper;

    private final ImagemService imagemService;

    public QuartoService(QuartoRepository repository, QuartoMapper mapper, ImagemService imagemService) {
        this.repository = repository;
        this.mapper = mapper;
        this.imagemService = imagemService;
    }

    public List<QuartoResponse> listar() {
        return mapper.toResponseList(repository.findAll());
    }

    public QuartoResponse buscar(Long id) {
        return repository.findById(id).map(mapper::toResponse).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não foi encontrado nenhum cliente com esse ID"));
    }

    public List<QuartoResponse> listarDisponiveis() {
        return mapper.toResponseList(repository.findAll().stream().filter(quarto -> quarto.getStatusQuarto().equals(StatusQuarto.DISPONIVEL)).toList());
    }

    public QuartoResponse cadastrar(QuartoRequest request, List<MultipartFile> arquivos) throws IOException {
        Quarto quarto = mapper.toEntity(request);

        quarto.setStatusQuarto(StatusQuarto.DISPONIVEL);

        for (MultipartFile arquivo : arquivos) {
            if (arquivo.isEmpty()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Uma das imagens está vazia");
            }

            Imagem imagem = Imagem.builder().arquivo(arquivo.getBytes()).tipoArquivo(arquivo.getContentType()).quarto(quarto).build();

            quarto.getImagens().add(imagem);
        }

        Quarto quartoSalvo = repository.save(quarto);

        return mapper.toResponse(quartoSalvo);
    }

    public QuartoResponse atualizar(Long id, QuartoUpdateRequest request) {
        Quarto quarto = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não foi encontrado nenhum cliente com esse ID"));

        mapper.updateEntity(request, quarto);

        Quarto quartoAtualizado = repository.save(quarto);
        return mapper.toResponse(quartoAtualizado);
    }

    public void excluir(Long id) {
        Quarto quarto = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não foi encontrado nenhum cliente com esse ID"));

        repository.deleteById(id);
    }

    public QuartoResponse disponibilizar(Long id) {
        Quarto quarto = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não foi encontrado nenhum cliente com esse ID"));

        quarto.setStatusQuarto(StatusQuarto.DISPONIVEL);
        return mapper.toResponse(repository.save(quarto));
    }

    public QuartoResponse ocupar(Long id) {
        Quarto quarto = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não foi encontrado nenhum cliente com esse ID"));

        quarto.setStatusQuarto(StatusQuarto.OCUPADO);
        return mapper.toResponse(repository.save(quarto));
    }

    public QuartoResponse reservar(Long id) {
        Quarto quarto = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não foi encontrado nenhum cliente com esse ID"));

        quarto.setStatusQuarto(StatusQuarto.RESERVADO);
        return mapper.toResponse(repository.save(quarto));
    }

    public QuartoResponse emManutencao(Long id) {
        Quarto quarto = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não foi encontrado nenhum cliente com esse ID"));

        quarto.setStatusQuarto(StatusQuarto.MANUTENCAO);
        return mapper.toResponse(repository.save(quarto));
    }

    public QuartoResponse emLimpeza(Long id) {
        Quarto quarto = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Não foi encontrado nenhum cliente com esse ID"));

        quarto.setStatusQuarto(StatusQuarto.EM_LIMPEZA);
        return mapper.toResponse(repository.save(quarto));
    }
}
