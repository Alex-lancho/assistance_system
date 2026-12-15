package system.assistance.modules.attendance.application.ports.in.notification;

import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.UUID;

public interface SubscribeNotificationUseCase {
    SseEmitter execute(UUID userId);
}
