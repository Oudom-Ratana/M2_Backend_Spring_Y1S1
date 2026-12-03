package kh.edu.istad.restapi.controller;

import jakarta.websocket.server.PathParam;
import kh.edu.istad.restapi.dto.CreateUserRequest;
import kh.edu.istad.restapi.dto.UserCreateRequest;
import kh.edu.istad.restapi.dto.UserResponse;
import kh.edu.istad.restapi.dto.UserUpdateRequest;
import kh.edu.istad.restapi.model.User;
import kh.edu.istad.restapi.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")

public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping("/paging")
//    public Page<UserResponse> getAllWithPaging(
//            @RequestParam(required = false, defaultValue = "0") int pageNumber,
//            @RequestParam(required = false, defaultValue = "25") int pageSize
//    ) {
//        return userService.getAllWithPaging(pageNumber, pageSize);
//    }
    public Page<UserResponse> getAllWithPaging(
            @RequestParam(required = false, defaultValue = "0") int pageNumber,
            @RequestParam(required = false, defaultValue = "25") int pageSize
    ){
        return userService.getAllWithPaging(pageNumber, pageSize);

    }
    @GetMapping()
    public List<UserResponse> getAll(){
        return userService.getAll();
    }

    @GetMapping("/{id}")
    public UserResponse getUserById(@PathVariable UUID id){
        return userService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
        public UserResponse create(@RequestBody UserCreateRequest request){
        return userService.create(request);
    }
    @PutMapping("/{id}")
    public UserResponse updateUserById(
            @PathVariable UUID id,
            @RequestBody UserUpdateRequest updateRequest
            ){
        return userService.updateById(id,updateRequest);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteUserById(@PathVariable UUID id){
        userService.deleteById(id);
    }

}
