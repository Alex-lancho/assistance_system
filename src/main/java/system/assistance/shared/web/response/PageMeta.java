package system.assistance.shared.web.response;

public record PageMeta(
        int page,          // 0-based
        int size,
        long totalItems,
        int totalPages,
        boolean hasNext,
        boolean hasPrevious
) {
}
