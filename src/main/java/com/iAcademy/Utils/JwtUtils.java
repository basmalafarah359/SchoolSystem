package com.iAcademy.Utils;

import com.iAcademy.Document.User;
import io.jsonwebtoken.ClaimsMutator;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtils {
    private long expriayionInMa =360L;
private String secret = "jbchkpgdukforspsfyyfhfkkg";

private SecretKey getSingingKey(){
    byte[]secretBytes =secret.getBytes(StandardCharsets.UTF_8);

    return Keys.hmacShaKeyFor(secretBytes);
}
public String generateToken(User user){
    Map<String,Object> claims=new HashMap<>();
    claims.put("role",user.getRole());
    claims.put("email",user.getEmail());

    return Jwts.builder()
               .setClaims(claims)
            .setSubject(user.getId())
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + expriayionInMa))
            .signWith(getSingingKey(), SignatureAlgorithm.HS256)
            .compact();

}

    }












