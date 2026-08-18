package com.levelupstore.service;

import com.levelupstore.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;

@Service
public class UsuarioDetailsService implements UserDetailsService {

    private final UsuarioRepository r;

    public UsuarioDetailsService(UsuarioRepository r) {
        this.r = r;
    }

    public UserDetails loadUserByUsername(String u) {
        var x = r.findByUsernameAndActivoTrue(u).orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
        var a = x.getRoles().stream().map(z -> new SimpleGrantedAuthority("ROLE_" + z.getRol())).collect(Collectors.toSet());
        return new User(x.getUsername(), x.getPassword(), a);
    }
}
