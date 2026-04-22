package com.campusai.common;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class JwtUtils {

    private static final String SECRET_KEY = "campusai_secret_key_2024_module_six_security";
    private static final long EXPIRATION_TIME = 7 * 24 * 60 * 60 * 1000;
    private static final long REMEMBER_ME_TIME = 30 * 24 * 60 * 60 * 1000;

    public static String generateToken(Long userId, String username, String nickname, Long merchantId, Integer type) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", userId);
        claims.put("username", username);
        claims.put("nickname", nickname);
        claims.put("merchantId", merchantId);
        claims.put("type", type);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }

    public static String generateRememberMeToken(Long userId, String username) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", userId);
        claims.put("username", username);

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + REMEMBER_ME_TIME))
                .signWith(SignatureAlgorithm.HS256, SECRET_KEY)
                .compact();
    }

    public static Claims parseToken(String token) {
        return Jwts.parser()
                .setSigningKey(SECRET_KEY)
                .parseClaimsJws(token)
                .getBody();
    }

    public static boolean isTokenExpired(String token) {
        try {
            Claims claims = parseToken(token);
            return claims.getExpiration().before(new Date());
        } catch (Exception e) {
            return true;
        }
    }

    public static Long getUserIdFromToken(String token) {
        try {
            Claims claims = parseToken(token);
            return claims.get("userId", Long.class);
        } catch (Exception e) {
            return null;
        }
    }

    public static String getUsernameFromToken(String token) {
        try {
            Claims claims = parseToken(token);
            return claims.getSubject();
        } catch (Exception e) {
            return null;
        }
    }

    public static Long getMerchantIdFromToken(String token) {
        try {
            Claims claims = parseToken(token);
            return claims.get("merchantId", Long.class);
        } catch (Exception e) {
            return null;
        }
    }

    public static Integer getTypeFromToken(String token) {
        try {
            Claims claims = parseToken(token);
            return claims.get("type", Integer.class);
        } catch (Exception e) {
            return null;
        }
    }

    public static String getNicknameFromToken(String token) {
        try {
            Claims claims = parseToken(token);
            return claims.get("nickname", String.class);
        } catch (Exception e) {
            return null;
        }
    }
}
