package algaworks.curso.repository.lancamento;

import algaworks.curso.model.Lancamento;
import algaworks.curso.projection.ResumoLancamento;
import algaworks.curso.repository.filter.LancamentoFilter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface LancamentoRepositoryQuery {

    Page<Lancamento> filtrar(LancamentoFilter lancamentoFilter, Pageable pageable);

    Page<ResumoLancamento> resumir(LancamentoFilter lancamentoFilter, Pageable pageable);
}