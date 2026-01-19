package com.veranikaalkhimionak.cloudnotes.authentication;

import com.veranikaalkhimionak.cloudnotes.entity.UserEntity;
import com.veranikaalkhimionak.cloudnotes.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private static final String USER_NOT_FOUND_EXCEPTION = "User not found for username: %s";

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity userEntity = userRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException(String.format(USER_NOT_FOUND_EXCEPTION, username)));
        List<GrantedAuthority> authorityList = List.of(new SimpleGrantedAuthority(userEntity.getRole()));
        return new User(userEntity.getEmail(), userEntity.getPassword(), authorityList);
    }
}
