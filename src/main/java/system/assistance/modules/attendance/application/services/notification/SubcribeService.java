package system.assistance.modules.attendance.application.services.notification;

import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import system.assistance.modules.attendance.application.ports.in.notification.SubscribeNotificationUseCase;
import system.assistance.modules.attendance.application.ports.out.NotificationRepositoryPort;

import java.util.UUID;

@Service
public class SubcribeService implements SubscribeNotificationUseCase {

    private final NotificationRepositoryPort notificationRepositoryPort;

    public SubcribeService(NotificationRepositoryPort notificationRepositoryPort) {
        this.notificationRepositoryPort = notificationRepositoryPort;
    }

    @Override
    public SseEmitter execute(UUID userId) {
        return notificationRepositoryPort.subscribe(userId);
    }
}
