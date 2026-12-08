package br.rocket.sistema.security;

import br.rocket.sistema.security.jwt.JwtTokenFilter;
import br.rocket.sistema.security.repositories.UserRepository;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


/**
 *
 * @author nckz06_
 */

@Configuration
@EnableWebSecurity
public class ApplicationSecurity {
    
    @Autowired
    private UserRepository userRepo;
    
    @Autowired
    private JwtTokenFilter jwtTokenFilter;
    
    @Bean
    public UserDetailsService userDetailsService() {
        return new UserDetailsService() {
                        
            @Override
            public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
                return userRepo.findByEmail(username)
                        .orElseThrow(
                        () -> new UsernameNotFoundException("User " + username + " not found"));
            }
            
        };
    }
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    @Bean
    public AuthenticationManager authenticationManager(
        AuthenticationConfiguration authConfig    
    ) throws Exception {
        return authConfig.getAuthenticationManager();
    }
    
    @Bean
    WebSecurityCustomizer webSecurityCustomizer() {
        return web -> web.ignoring()
                .requestMatchers("/h2-console/**");
    }
    
    @Bean
    public SecurityFilterChain configure(HttpSecurity http) throws Exception {
            
        http.csrf(csrf -> csrf.disable());
        
        // http.sesionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS);;
        http.sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
        
        // Desabilita segurança nos endpoints auth/login e public
        // O restante deve ser authenticated();
        http.authorizeHttpRequests((authz) -> authz
                .requestMatchers("/", "/index.html", "/auth/login", "/docs/**", "/swagger-ui/**", "/v3/api-docs/**").permitAll()
                .requestMatchers("/css/**", "/js/**", "/images/**", "/favicon.ico").permitAll()
                .requestMatchers("/error").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/tutores/cadastro").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/tutores/me").hasRole("USER")
                .requestMatchers("/api/**").hasAnyRole("ADMIN", "RECEPCAO", "PROFISSIONAL")
                .anyRequest().authenticated()
        );
        
        http.exceptionHandling((exception) -> exception.authenticationEntryPoint(
                (request, response, ex) -> {
                    response.sendError(
                            HttpServletResponse.SC_UNAUTHORIZED,
                            ex.getMessage()
                    );
                }
        ));
        
        http.addFilterBefore(jwtTokenFilter, UsernamePasswordAuthenticationFilter.class);
        
        return http.build();
        
    }
    
}
