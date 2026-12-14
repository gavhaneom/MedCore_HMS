package com.medcore.controller;

import com.medcore.model.*;
import com.medcore.repository.AppUserRepository;
import com.medcore.security.JwtService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final AppUserRepository users; private final PasswordEncoder encoder; private final JwtService jwt;
 public AuthController(AppUserRepository users,PasswordEncoder encoder,JwtService jwt){this.users=users;this.encoder=encoder;this.jwt=jwt;}
 public record RegisterRequest(@NotBlank String fullName,@Email @NotBlank String email,@Size(min=8) String password){}
 public record LoginRequest(@Email String email,@NotBlank String password){}
 @PostMapping("/register") public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest r){
  if(users.findByEmail(r.email()).isPresent()) return ResponseEntity.badRequest().body(Map.of("message","Email already registered"));
  AppUser u=new AppUser();u.setFullName(r.fullName());u.setEmail(r.email());u.setPassword(encoder.encode(r.password()));u.setRole(Role.HOSPITAL_ADMIN);users.save(u);
  return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("message","Account created. Please sign in."));
 }
 @PostMapping("/login") public ResponseEntity<?> login(@Valid @RequestBody LoginRequest r){
  return users.findByEmail(r.email()).filter(u->encoder.matches(r.password(),u.getPassword()))
   .<ResponseEntity<?>>map(u->ResponseEntity.ok(Map.of("token",jwt.generate(u.getEmail(),u.getRole().name()),"name",u.getFullName(),"role",u.getRole().name(),"email",u.getEmail())))
   .orElseGet(()->ResponseEntity.status(401).body(Map.of("message","Invalid email or password")));
 }
}
