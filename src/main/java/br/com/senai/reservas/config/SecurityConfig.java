// Pacote Java: deve corresponder à estrutura de diretórios. Se renomear, ajuste imports também.
package br.com.senai.reservas.config;

// Imports: trazem tipos e anotações usados nesta classe.
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

// Classe de configuração do Spring.
@Configuration
// Habilita configuração de segurança web.
@EnableWebSecurity
// Define autenticação Basic e quais rotas são públicas.
public class SecurityConfig {

    // Registra o objeto retornado no container Spring.
    @Bean
    // Configura o filtro que decide se cada requisição pode passar.
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // API stateless com Basic: não usa cookie de sessão, então CSRF não se aplica
                .csrf(csrf -> csrf.disable())
                // Não mantém sessão no servidor.
                .sessionManagement(sessao -> sessao.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        // Libera esta rota sem credenciais.
                        .requestMatchers("/status").permitAll()
                        // Sem isso, um erro interno viraria 401 em vez de mostrar a falha real
                        // Libera esta rota sem credenciais.
                        .requestMatchers("/error").permitAll()
                        // Exige login para todas as demais rotas.
                        .anyRequest().authenticated())
                // Sem credenciais ou com credenciais erradas -> 401 + WWW-Authenticate: Basic
                // Ativa autenticação HTTP Basic; use HTTPS em produção.
                .httpBasic(Customizer.withDefaults());
        return http.build();
    }

    // Registra o objeto retornado no container Spring.
    @Bean
    // Define BCrypt para codificar senhas.
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Um único usuário em memória, exigido pelo enunciado. A senha é guardada já codificada (BCrypt).
    // Registra o objeto retornado no container Spring.
    @Bean
    // Cria usuário de teste em memória; não é uma conta do PostgreSQL.
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        UserDetails avaliador = User.withUsername("avaliador")
                .password(passwordEncoder.encode("senai123"))
                .roles("AVALIADOR")
                .build();
        return new InMemoryUserDetailsManager(avaliador);
    }
}
