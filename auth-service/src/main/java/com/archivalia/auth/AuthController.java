package com.archivalia.auth;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final JwtService jwt;
    public AuthController(JwtService jwt){ this.jwt=jwt; }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String,String> body) {
        String u=body.get("username"), p=body.get("password");
        String role=null;
        if ("user".equals(u) && "user123".equals(p)) role="USER";
        if ("admin".equals(u) && "admin123".equals(p)) role="ADMIN";
        if (role==null) return ResponseEntity.status(401).body(Map.of("error","Invalid credentials"));
        return ResponseEntity.ok(Map.of("token",jwt.generate(u,role),"username",u,"role",role));
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String,String> body) {
        String u=body.getOrDefault("username","new-user");
        return ResponseEntity.ok(Map.of("message","Demo registration successful","username",u,"next","Use the demo credentials for authentication in this academic build."));
    }
}
