package algaworks.curso.security;

import algaworks.curso.model.Usuario;
import algaworks.curso.repository.UsuarioRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppUserDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public AppUserDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário e/ou senha incorretos"));

        List<GrantedAuthority> authorities = usuario.getPermissoes().stream()
                .map(p -> (GrantedAuthority) new SimpleGrantedAuthority(p.getDescricao().toUpperCase()))
                .toList();

        return new User(usuario.getEmail(), usuario.getSenha(), authorities);
    }
}