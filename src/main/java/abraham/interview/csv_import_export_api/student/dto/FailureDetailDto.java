package abraham.interview.csv_import_export_api.student.dto;

public record FailureDetailDto(
        int row,
        String reason) {
}
