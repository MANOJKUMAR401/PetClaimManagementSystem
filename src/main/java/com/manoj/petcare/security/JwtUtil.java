package com.manoj.petcare.security; // idi package declaration

// You’re using io.jsonwebtoken (JJWT) library internally — that’s the actual implementation // JJWT library use chestunnav
// generate token // token create cheyadaniki
// validate token // token validate cheyadaniki
// extract data // token nundi data extract cheyadaniki

import java.util.Date; // date/time kosam use chestundi
import java.security.Key; // secure key representation kosam
import io.jsonwebtoken.Jwts; // JWT create & parse cheyadaniki main class
import io.jsonwebtoken.SignatureAlgorithm; // token sign cheyadaniki algorithm (HS256)
import io.jsonwebtoken.security.Keys; // secret string ni Key ga convert cheyadaniki
import org.springframework.stereotype.Component; // Spring bean ga mark cheyadaniki

@Component // Spring container lo bean ga register avutundi
public class JwtUtil {  // JWT operations handle cheyadaniki utility class

    private String secret = "manoj_secret_key_manually_extend_length"; // token sign cheyadaniki secret key
    private Key key = Keys.hmacShaKeyFor(secret.getBytes()); // secret string ni secure Key object ga convert chestundi
    public String generateToken(String email) // email base chesi token create chestundi
    {
    return Jwts.builder().setSubject(email).setIssuedAt(new Date()).setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)).signWith(key, SignatureAlgorithm.HS256).compact(); 
                   // token build start chestundi
                  // user identity (email) ni store chestundi
                 // token create ayina time
                // 1 hour expiry set chestundi
               // secret key + HS256 tho sign chestundi
              // final JWT string generate chestundI
    }

    public String extractEmail(String token) // token nundi email extract cheyadaniki
    {
        return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token) .getBody().getSubject();
                  // parser create chestundi
                 // same secret key tho validate chestundi
                // parser build chestundi
               // token decode + validate (signature + expiry)
              // token content (claims) tiskuntundi
             // email return chestundi
    }
}

/*
 JwtUtil: token generate + validate + data extract chestundi // utility role
 JwtFilter: request ni intercept chesi token validate chestundi // filter role
 SecurityConfig: endpoints ni secure/public ga define chestundi // config role
*/

// Old version → string secret ❌ // insecure approach
// New version → Key object ✅ // secure approach

/* Simple flow:

Step 1 (Login time): // login process
Username + password correct → generateToken() // token create chestundi
Token create avthundi (email + time + signature) // JWT ready

Step 2 (Next request): // subsequent requests
User token pampistadu (Authorization header lo) // client token pampistadu

Validation process: // validation jarugutundi
Secret key tho signature verify chestundi // fake token aa check chestundi
Expiry check chestundi // token expire ayinda check chestundi
Valid ayithe → email extract chestundi // success case
*/