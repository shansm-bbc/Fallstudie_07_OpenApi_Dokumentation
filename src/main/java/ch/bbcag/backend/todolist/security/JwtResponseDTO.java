package ch.bbcag.backend.todolist.security;


public record JwtResponseDTO(String accessToken, String username) {}
