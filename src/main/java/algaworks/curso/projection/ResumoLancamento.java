package algaworks.curso.projection;

import algaworks.curso.model.TipoLancamento;
import java.math.BigDecimal;
import java.time.LocalDate;


public record ResumoLancamento(

        Long codigo,
        String descricao,
        LocalDate dataVencimento,
        LocalDate dataPagamento,
        BigDecimal valor,
        TipoLancamento tipo,
        String categoria,
        String pessoa) {
}
