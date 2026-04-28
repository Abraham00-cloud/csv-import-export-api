package abraham.interview.csv_import_export_api.student.dto;

import java.util.List;

public record StudentResponseDto(
    Long id,
    String firstName,
    String lastName,
    String email,
    Integer age,
    String course
) {
}
