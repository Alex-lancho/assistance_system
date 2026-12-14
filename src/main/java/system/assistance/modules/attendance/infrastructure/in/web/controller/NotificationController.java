package system.assistance.modules.attendance.infrastructure.in.web.controller;

import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import system.assistance.modules.attendance.application.ports.in.SubscribeNotificationUseCase;

import java.io.IOException;
import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/notifications")
public class NotificationController {
    private final SubscribeNotificationUseCase subscribeNotificationUseCase;

    public NotificationController(
        SubscribeNotificationUseCase subscribeNotificationUseCase
    ) {
        this.subscribeNotificationUseCase = subscribeNotificationUseCase;
    }

    @GetMapping(value =  "/subscribe", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public SseEmitter subscribe(Authentication authentication) {
        Jwt jwt = (Jwt) authentication.getPrincipal();
        // Identificador del usuario
        UUID userId = UUID.fromString(jwt.getSubject());
        System.out.println(userId);
// Correo electrónico
        String email = jwt.getClaimAsString("email");
            System.out.println(email);

// Todos los claims
        Map<String, Object> claims = jwt.getClaims();
        System.out.println(claims);
// Fecha de expiración
        Instant expiration = jwt.getExpiresAt();
        System.out.println(expiration);
// Token original completo
        String token = jwt.getTokenValue();
        System.out.println(token);
        return  subscribeNotificationUseCase.execute(userId);
    }
}
