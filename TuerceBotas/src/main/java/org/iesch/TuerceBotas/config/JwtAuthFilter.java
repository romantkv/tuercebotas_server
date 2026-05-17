package org.iesch.TuerceBotas.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {

    private final JwtUtils jwtUtils;

    @Override
    protected void doFilterInternal(HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull FilterChain filterChain)
            throws ServletException, IOException {

        //Busca la cabecera authorization
        String authHeader = request.getHeader("Authorization");

        //comprueba si existe y si empieza por Bearer
        if (authHeader != null && authHeader.startsWith("Bearer ")){
            String token = authHeader.substring(7); //Se quita la palabra bearer

            //Se valida el token
            if (jwtUtils.validateToken(token)){

                //Sacamos el uuid del token
                String uuid = jwtUtils.extractUuid(token);
                String role = jwtUtils.extractRole(token);

                List<GrantedAuthority> authorities = new ArrayList<>();
                authorities.add(new SimpleGrantedAuthority("ROLE_"+role));

                //Se avisa a springSecurity que el usuario es legitimo y que puede pasar
                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(uuid, null, authorities);

                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }

        //Se sigue la cadena de filtros pase lo que pase
        //Spring Security bloqueara la peticion mas adelante
        filterChain.doFilter(request,response);
    }
}
