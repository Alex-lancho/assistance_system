package system.assistance.shared.web.response;

import java.util.List;

public record PageResponse<T>(
        List<T> companies,
        PageMeta meta
) {}