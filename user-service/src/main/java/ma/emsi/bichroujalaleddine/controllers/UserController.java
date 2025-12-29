package ma.emsi.bichroujalaleddine.controllers;

import lombok.extern.slf4j.Slf4j;
import ma.emsi.bichroujalaleddine.dtos.UserDto;
import ma.emsi.bichroujalaleddine.services.IUserService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
@Slf4j
public class UserController {

    private final IUserService userService;

    public UserController(IUserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserDto addUser(@RequestBody UserDto userDto) {
        log.info("=== POST /users appelé ===");
        return userService.addUser(userDto);
    }

    @PutMapping
    public UserDto updateUser(@RequestBody UserDto userDto) {
        log.info("=== PUT /users appelé ===");
        return userService.updateUser(userDto);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable("id") Long id) {
        log.info("=== DELETE /users/{} appelé ===", id);
        userService.deleteUser(id);
    }

    @GetMapping
    public List<UserDto> selectUsers() {
        log.info("=== GET /users appelé ===");
        return userService.selectUsers();
    }

    @GetMapping("/{id}")
    public UserDto getUserById(@PathVariable("id") Long id) {
        log.info("=== GET /users/{} appelé ===", id);
        return userService.getUserById(id);
    }
}
