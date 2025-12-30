package com.premier.premier_league.domain.user;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String usernameOrEmail) throws UsernameNotFoundException {

        String value = usernameOrEmail == null ? "" : usernameOrEmail.trim();

        String email = value.toLowerCase();

        User user = repo.findByEmail(email)
                .or(() -> repo.findByName(value))
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + value));

        // List<SimpleGrantedAuthority> authorities = List.of();
        List<SimpleGrantedAuthority> authorities =
                List.of(new SimpleGrantedAuthority("ROLE_USER"));

        String principal = (user.getEmail() != null && !user.getEmail().isBlank())
                ? user.getEmail()
                : user.getName();

        return new org.springframework.security.core.userdetails.User(
                principal,
                user.getPassword(),
                authorities
        );
    }
}
