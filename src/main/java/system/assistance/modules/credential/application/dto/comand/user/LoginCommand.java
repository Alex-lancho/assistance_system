package system.assistance.modules.credential.application.dto.comand.user;

public record LoginCommand(
        String email,
        String password
) {
}
