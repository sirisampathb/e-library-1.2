package com.archivalia.gateway;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.cloud.gateway.filter.*;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import java.nio.charset.StandardCharsets;

@Component
public class JwtGatewayFilter implements GlobalFilter, Ordered {
 private final byte[] key="PS038-Archivalia-Demo-Secret-Key-2026-Long".getBytes(StandardCharsets.UTF_8);
 public Mono<Void> filter(ServerWebExchange ex, GatewayFilterChain chain){
   String path=ex.getRequest().getURI().getPath();
   if(path.startsWith("/api/auth/")) return chain.filter(ex);
   String h=ex.getRequest().getHeaders().getFirst("Authorization");
   if(h==null || !h.startsWith("Bearer ")){
     ex.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED); return ex.getResponse().setComplete();
   }
   try{
     Jwts.parser().verifyWith(Keys.hmacShaKeyFor(key)).build().parseSignedClaims(h.substring(7));
     return chain.filter(ex);
   }catch(Exception e){
     ex.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED); return ex.getResponse().setComplete();
   }
 }
 public int getOrder(){return -1;}
}
