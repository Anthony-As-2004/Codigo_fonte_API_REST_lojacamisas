package com.projeto.lojacamisas.security;

import com.projeto.lojacamisas.domain.Cliente;
import com.projeto.lojacamisas.repository.ClienteRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final ClienteRepository repository;

    public CustomUserDetailsService(ClienteRepository repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Cliente cliente = repository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado com o email: " + email));

        
        SimpleGrantedAuthority authority = new SimpleGrantedAuthority(cliente.getPerfil().name());

        return new User(cliente.getEmail(), cliente.getSenha(), Collections.singletonList(authority));
    }
}