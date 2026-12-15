package system.assistance.modules.attendance.infrastructure.in.web.controller;

import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import system.assistance.modules.attendance.application.ports.in.notification.SubscribeNotificationUseCase;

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
    public SseEmitter subscribe(@AuthenticationPrincipal Jwt jwt) {
        UUID userId = UUID.fromString(jwt.getSubject());
        return  subscribeNotificationUseCase.execute(userId);
    }


}
