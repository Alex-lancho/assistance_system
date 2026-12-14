package system.assistance.modules.attendance.application.services;

import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import system.assistance.modules.attendance.application.ports.in.SubscribeNotificationUseCase;
import system.assistance.modules.attendance.application.ports.out.NotificationPort;

import java.util.UUID;

@Service
public class SubcribeNotificationService implements SubscribeNotificationUseCase{

    private final NotificationPort notificationPort;

    public SubcribeNotificationService(NotificationPort notificationPort) {
        this.notificationPort = notificationPort;
    }

    @Override
    public SseEmitter execute(UUID userId) {
        return notificationPort.subscribe(userId);
    }
}
