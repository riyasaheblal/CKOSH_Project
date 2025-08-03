package com.kyc.serviceimpl;

import io.jsonwebtoken.Claims;
import java.security.Key;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.kyc.model.Login;
import com.kyc.security.JwtKeyProvider;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.SignatureException;

@Component
public class jwtutil {
	@Autowired
	private TokenBlacklistService tokenBlacklistService;
	
	public static final String SIGNING_KEY = "devglan123r";
	//ES256 //RS256
 //   private static final Key SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.ES256);

  //  private static final Key SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    		//Keys.secretKeyFor(SignatureAlgorithm.HS256);

    public String generateToken(Login login,int role) {
    	
        return Jwts.builder()
                .setSubject(login.getLoginId())
                .claim("bankCode", login.getBankCode()) // Ensure case matches `extractBankCode`
                .claim("userId", login.getLoginId())
                .claim("password", login.getPassword())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60)) // 1-hour expiration
            //    .signWith(SECRET_KEY) // Use the Key directly
                .signWith(JwtKeyProvider.getPrivateKey(), SignatureAlgorithm.ES256) // Signing with Private Key
                .compact();
    }

   

    public Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(JwtKeyProvider.getPublicKey()) // Verifying with Public Key
            //    .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String extractBankCode(String token) {
        return extractAllClaims(token).get("bankCode", String.class); // Case match with `generateToken`
    }

    public String extractuserId(String token) {
        return extractAllClaims(token).get("userId", String.class); 
    }
    public String extractpwd(String token) {
        return extractAllClaims(token).get("password", String.class); 
    }
    public boolean isTokenExpired(String token) {
        return extractAllClaims(token).getExpiration().before(new Date());
    }

//    public boolean validateToken(String token) {
//        try {
//            Jwts.parserBuilder().setSigningKey(SECRET_KEY).build().parseClaimsJws(token);
//            return true;
//        } catch (SignatureException e) {
//            System.out.println("Invalid JWT signature: " + e.getMessage());
//            return false;
//        } catch (ExpiredJwtException e) {
//            System.out.println("JWT token has expired: " + e.getMessage());
//            return false;
//        } catch (Exception e) {
//            System.out.println("JWT validation error: " + e.getMessage());
//            return false;
//        }
//    }
    
    
    public boolean validateToken(String token) {
        try {
            if (tokenBlacklistService.isBlacklisted(token)) {
                System.out.println("Token is blacklisted.");
                return false;
            }
            Jwts.parserBuilder()
            .setSigningKey(JwtKeyProvider.getPublicKey()) // Verify with Public Key
        //    .setSigningKey(SECRET_KEY)
            .build()
            .parseClaimsJws(token);
            return true;
        } catch (SignatureException e) {
            System.out.println("Invalid JWT signature: " + e.getMessage());
            return false;
        } catch (ExpiredJwtException e) {
            System.out.println("JWT token has expired: " + e.getMessage());
            return false;
        } catch (Exception e) {
            System.out.println("JWT validation error: " + e.getMessage());
            return false;
        }
    }

}
