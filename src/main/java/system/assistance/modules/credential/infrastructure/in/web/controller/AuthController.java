package system.assistance.modules.credential.infrastructure.in.web.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import system.assistance.modules.credential.application.dto.comand.user.LoginCommand;
import system.assistance.modules.credential.application.dto.result.user.LoginResult;
import system.assistance.modules.credential.application.ports.in.user.LoginUseCase;
import system.assistance.modules.credential.infrastructure.in.web.dto.mapper.LoginWebMapper;
import system.assistance.modules.credential.infrastructure.in.web.dto.request.login.LoginRequest;
import system.assistance.modules.credential.infrastructure.in.web.dto.response.login.LoginResponse;
import system.assistance.shared.web.response.ApiResponse;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final LoginUseCase loginUseCase;

    public AuthController(LoginUseCase loginUseCase) {
        this.loginUseCase = loginUseCase;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(
            @Valid @RequestBody LoginRequest request
    ) {

        LoginCommand command = LoginWebMapper.toCommand(request);

        LoginResult result = loginUseCase.login(command);

        LoginResponse response = LoginWebMapper.toResponse(result);

        return ResponseEntity.ok(
                ApiResponse.ok(
                        HttpStatus.OK.value(),
                        "Inicio de sesión exitoso",
                        response
                )
        );
    }
}
