package abraham.interview.csv_import_export_api.student.dto;

import java.util.List;

public record ImportSummaryDto(
        int totalRows,
        int imported,
        int failed,
        List<FailureDetailDto> failures
) {
}
