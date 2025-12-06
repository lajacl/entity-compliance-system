/* package edu.gsu.cs.compliance;

import java.security.Key;
import java.util.Base64;

import io.jsonwebtoken.Jwts;

public class SecretKeyGenerator {
    public static void main(String[] args) {
        // Generate a secure random key for HS512 (512 bits)
        Key key = Jwts.SIG.HS256.key().build(); 
        // Encode the key to Base64 to make it a safe string for property files/env vars
        String secretString = Base64.getEncoder().encodeToString(key.getEncoded());
        System.out.println("Generated Secret Key: " + secretString);
        // hRfu2h/mk0c82klhp8lmZDbmKEqRMPRSSylN+M+ubmk=
    }
}
 */