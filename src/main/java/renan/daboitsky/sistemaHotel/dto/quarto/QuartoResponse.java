package renan.daboitsky.sistemaHotel.dto.quarto;

import renan.daboitsky.sistemaHotel.dto.imagem.ImagemResponse;
import renan.daboitsky.sistemaHotel.enums.StatusQuarto;
import renan.daboitsky.sistemaHotel.enums.TipoQuarto;

import java.util.List;

public record QuartoResponse(
        Long id,
        Integer numero,
        TipoQuarto tipo,
        Integer capacidade,
        Double preco,
        StatusQuarto status,
        List<ImagemResponse> imagens
) {}
