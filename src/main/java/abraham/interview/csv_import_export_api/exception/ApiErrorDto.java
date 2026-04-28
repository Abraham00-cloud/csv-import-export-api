package abraham.interview.csv_import_export_api.exception;

import java.time.LocalDateTime;

public record ApiErrorDto(
        String path,
        int status,
        String message,
        LocalDateTime timestamp
) {
}
