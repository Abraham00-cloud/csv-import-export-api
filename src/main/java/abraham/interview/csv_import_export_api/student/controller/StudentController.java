package abraham.interview.csv_import_export_api.student.controller;

import abraham.interview.csv_import_export_api.student.dto.ImportSummaryDto;
import abraham.interview.csv_import_export_api.student.dto.StudentResponseDto;
import abraham.interview.csv_import_export_api.student.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/students")
@Tag(name = "Student Records", description = "Endpoints for importing, exporting, and managing students via CSV")
public class StudentController {
    private final StudentService studentService;

    @PostMapping(value = "/import", consumes = {"multipart/form-data"})
    @Operation(summary = "Import students from CSV",
            description = "Upload a CSV file containing student records. Duplicates will be skipped.")
    public ImportSummaryDto importStudent(@RequestParam("file") MultipartFile file) throws IOException {
        if (file.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "File is empty");
        }

        String type = file.getContentType();
        if (type == null || !type.equals("text/csv")) {
            throw new ResponseStatusException(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "Please upload a CSV file");
        }
        return studentService.importStudent(file.getInputStream());
    }

    @GetMapping("/export")
    public void exportToCsv(HttpServletResponse response) throws IOException {
        response.setContentType("text/csv");
        response.setHeader(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=students_export.csv");

        studentService.exportStudentToCsv(response.getWriter());
    }

    @GetMapping("/{id}")
    public StudentResponseDto getStudent(@PathVariable("id") Long studentId) {
        return studentService.getStudentById(studentId);
    }

    @GetMapping
    @Operation(summary = "Get paginated students", description = "Returns a page of students with metadata")
    public Page<StudentResponseDto> getAllStudents(
            @ParameterObject Pageable pageable) {
        return studentService.getAllStudents(pageable);
    }
}
