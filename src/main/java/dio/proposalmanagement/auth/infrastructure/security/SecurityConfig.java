package dio.proposalmanagement.auth.infrastructure.security;

import dio.proposalmanagement.auth.domain.UserRole;
import dio.proposalmanagement.auth.infrastructure.persistence.entity.User;
import dio.proposalmanagement.auth.infrastructure.persistence.repository.UserRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http, RestUsernameAuthenticationFilter restUsernameAuthenticationFilter) throws Exception {

       http
               .csrf(AbstractHttpConfigurer::disable)

               .securityContext(context ->context.requireExplicitSave(false))

               .authorizeHttpRequests(
               authorizeRequests -> authorizeRequests
                       .requestMatchers("/api/auth/login").permitAll()
                       .anyRequest().authenticated())

               .addFilterAt(restUsernameAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
   //            .formLogin(Customizer.withDefaults());

               return http.build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    CommandLineRunner initDataBase(UserRepository userRepository, PasswordEncoder passwordEncoder) {

        return args -> {
            if(userRepository.count() == 0) {

                User fitnessInfluencer = new User();
                fitnessInfluencer.setUsername("fitness_vibe");
                fitnessInfluencer.setPassword(passwordEncoder.encode("password"));
                fitnessInfluencer.setRole(UserRole.ROLE_INFLUENCER);


                User techInfluencer = new User();
                techInfluencer.setUsername("tech");
                techInfluencer.setPassword(passwordEncoder.encode("password"));
                techInfluencer.setRole(UserRole.ROLE_INFLUENCER);

                User brand = new User();
                brand.setUsername("brand");
                brand.setPassword(passwordEncoder.encode("password"));
                brand.setRole(UserRole.ROLE_BRAND);

                userRepository.saveAll(List.of(fitnessInfluencer, techInfluencer, brand));
            }
        };
    }
}
