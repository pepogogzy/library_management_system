package mk.ukim.finki.emt.lab1.service.application;

import mk.ukim.finki.emt.lab1.dto.CreateUserDto;
import mk.ukim.finki.emt.lab1.dto.DisplayUserDto;
import mk.ukim.finki.emt.lab1.dto.LoginUserDto;

import java.util.Optional;

public interface UserApplicationService {

    Optional<DisplayUserDto> register(CreateUserDto createUserDto);

    Optional<DisplayUserDto> login(LoginUserDto loginUserDto);

    Optional<DisplayUserDto> findByUsername(String username);
}
