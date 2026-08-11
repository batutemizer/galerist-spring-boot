package com.batutemizer.galerist.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureAlgorithm;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.security.Signature;
import java.util.Date;
import java.util.function.Function;

@Service
public class JwtService {

    public static final String  SECRET_KEY = "yctZiY0cwj5GP23mLq57dGs72n4sgSKeE/MgddV7WyA=";

    public String generateToken(UserDetails userDetails) {
        return Jwts.builder()
                .subject(userDetails.getUsername())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+ 1000*60*60*2))
                .signWith(getSignKey())
                .compact();
    }


    public Claims getClaimsFromToken(String token) {
       Claims claims= Jwts.parser()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
       return claims;
    }



    public <T> T exportToken(String token, Function<Claims, T> claimsFunc) {

        Claims claims = getClaimsFromToken(token);

        return claimsFunc.apply(claims);
    }

    public String getUsernameFromToken(String token) {
       return exportToken(token,Claims::getSubject);
    }

    public boolean isTokenValid(String token) {
        Date expireDate = exportToken(token,Claims::getExpiration);
        return new Date().before(expireDate);
    }


    public SecretKey getSignKey() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }
}
