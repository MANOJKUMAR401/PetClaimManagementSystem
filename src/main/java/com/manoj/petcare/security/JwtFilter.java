package com.manoj.petcare.security; // idi package declaration

// Spring Security ki "user authenticated" ani cheppali // authentication concept explain chestundi
// Spring Security ki "user authenticated" ani cheppali // duplicate comment

import java.io.IOException; // IO exceptions kosam
import java.util.List; // List use cheyadaniki

import org.springframework.beans.factory.annotation.Autowired; // dependency injection kosam
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken; // authentication object create cheyadaniki
import org.springframework.security.core.authority.SimpleGrantedAuthority; // roles ni authorities ga convert cheyadaniki
import org.springframework.security.core.context.SecurityContextHolder; // security context lo auth store cheyadaniki
import org.springframework.stereotype.Component; // Spring bean ga mark cheyadaniki
import org.springframework.web.filter.OncePerRequestFilter; // request ki okasari matrame run avvadaniki

import com.manoj.petcare.Repository.UserRepository; // user repository import
import com.manoj.petcare.entity.User; // User entity import

import jakarta.servlet.FilterChain; // filter chain kosam
import jakarta.servlet.ServletException; // servlet exception
import jakarta.servlet.http.HttpServletRequest; // HTTP request
import jakarta.servlet.http.HttpServletResponse; // HTTP response

@Component  // Spring bean ga register chestundi
public class JwtFilter extends OncePerRequestFilter { // prati request ki okasari run avutundi filter

    @Autowired
    private JwtUtil jwtUtil; // JWT validate & extract cheyadaniki use avutundi

    @Autowired
    private UserRepository userRepository; // DB nundi user fetch cheyadaniki

    @Override
    protected void doFilterInternal(HttpServletRequest request,HttpServletResponse response,  FilterChain filterChain) throws ServletException, IOException   // incoming request// response object // next filters chain
                                    
       { 
        String header = request.getHeader("Authorization"); // Authorization header nundi token tiskuntundi

        if (header != null && header.startsWith("Bearer ")) { // header unda & correct format lo unda ani check

            String token = header.substring(7); // "Bearer " remove chesi actual token tiskuntundi

            String email = jwtUtil.extractEmail(token); // token nundi email extract chestundi

            System.out.println("Authenticated user: " + email); // debug kosam print chestundi

            if (email != null) { // email valid aithe

                User user = userRepository.findByEmail(email).orElse(null); // DB lo user ni search chestundi

                if (user != null) { // user exist aithe

                    List<SimpleGrantedAuthority> authorities = List.of( new SimpleGrantedAuthority(user.getRole()) //roles ni list ga create chestundi AND  user role ni authority ga convert chestundi
                            
                    );

                    UsernamePasswordAuthenticationToken auth = // authentication object create chestundi
                    		
                            new UsernamePasswordAuthenticationToken( email, null, authorities );
                                    // principal (user identity)
                                    // password avasaram ledu ikkada
                                    // roles assign chestundi
                      
                    SecurityContextHolder.getContext().setAuthentication(auth); // Spring Security ki user authenticated ani chepthundi
                }
            }
        }

        filterChain.doFilter(request, response); //This line = “continue the request flow” to controller
    }
}

/*
 JwtUtil token generate & validate chestundi // utility role explain chestundi
 JwtFilter request ni intercept chesi token validate chestundi // filter role explain chestundi
 
 Flow:
 Read Token → Validate → Load User → Set Authentication → Continue Request // complete flow
*/