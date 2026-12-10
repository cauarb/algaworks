package algaworks.curso.repository.pessoa;

import algaworks.curso.model.Pessoa;
import algaworks.curso.repository.filter.PessoaFilter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PessoaRepositoryQuery {

    Page<Pessoa> filtrar(PessoaFilter pessoaFilter, Pageable pageable);
}
