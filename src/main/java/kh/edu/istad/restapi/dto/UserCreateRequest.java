package kh.edu.istad.restapi.dto;



public record UserCreateRequest(
        String name,
        String username,
        String password
) {
}
