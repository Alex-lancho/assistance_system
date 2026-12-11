package system.assistance.modules.credential.application.ports.out.user;

public interface PasswordHasherPort {
    boolean matches(String rawPassword, String passwordHash);
    String hash(String raw);
}
