package renan.daboitsky.sistemaHotel.dto.imagem;

public record ImagemRequest(
        byte[] arquivo,
        String tipoArquivo,
        Long quartoId
) {}
