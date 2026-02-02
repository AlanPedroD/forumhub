package br.com.alan.forumhub.controller;

import br.com.alan.forumhub.dto.LoginDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Map;

@RestController
@RequestMapping("/login")
public class AuthController {

    private final JwtEncoder jwtEncoder;

    public AuthController(JwtEncoder jwtEncoder) {
        this.jwtEncoder = jwtEncoder;
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> login(@RequestBody @Valid LoginDTO dados) {

        // ✅ Login simples para o desafio (sem banco de usuários por enquanto)
        if (!dados.getLogin().equals("admin") || !dados.getSenha().equals("123")) {
            return ResponseEntity.status(401).body(Map.of("erro", "Credenciais inválidas"));
        }

        Instant agora = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("forumhub")
                .subject(dados.getLogin())
                .issuedAt(agora)
                .expiresAt(agora.plus(30, ChronoUnit.MINUTES))
                .build();

        var header = JwsHeader.with(MacAlgorithm.HS256).build();
        String token = jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();

        return ResponseEntity.ok(Map.of("token", token));
    }
}
