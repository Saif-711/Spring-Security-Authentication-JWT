package Config;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.logging.Logger;
@Component
public class JwtFilter extends OncePerRequestFilter {
    @Autowired
    private JwtHelper jwtHelper;
    @Autowired
    private UserDetailsService userDetailsService;
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        System.out.println("Filter is Running ...");
        String header=request.getHeader("Authorization");
        String token=null;
        if(header!=null&&header.startsWith("Bearer ")) {
             token= header.substring(7);
        }
        if(token==null){
            //go to the next filter
            filterChain.doFilter(request,response);
            return;
        }
        String username=jwtHelper.extractUsername(token);
        if(username!=null) {
            UserDetails userDetails=userDetailsService.loadUserByUsername(username);
            boolean isTokenValid=jwtHelper.isTokenValid(token,userDetails);
            if(isTokenValid) {
                var authenticationToken=
                 new UsernamePasswordAuthenticationToken(
                        username
                       ,null
                       ,userDetails.getAuthorities()
                 );
                authenticationToken.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            }

        }
        filterChain.doFilter(request,response);
    }
}
