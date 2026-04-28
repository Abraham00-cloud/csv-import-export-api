package abraham.interview.csv_import_export_api.student.service;

import abraham.interview.csv_import_export_api.student.dto.FailureDetailDto;
import abraham.interview.csv_import_export_api.student.dto.ImportSummaryDto;
import abraham.interview.csv_import_export_api.student.dto.StudentResponseDto;
import abraham.interview.csv_import_export_api.student.mapper.StudentMapper;
import abraham.interview.csv_import_export_api.student.model.Student;
import abraham.interview.csv_import_export_api.student.repository.StudentRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;


    public ImportSummaryDto importStudent(InputStream inputStream) throws IOException {
        int totalRows = 0;
        int imported = 0;
        List<FailureDetailDto> failures = new ArrayList<>();
        try (
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
            CSVParser csvParser = new CSVParser(reader, CSVFormat.DEFAULT.builder()
                    .setHeader()
                    .setSkipHeaderRecord(true)
                    .setIgnoreHeaderCase(true)
                    .setTrim(true)
                    .build())) {
                List<CSVRecord> csvRecords = csvParser.getRecords();
                totalRows = csvRecords.size();

            for (int i = 0; i < csvRecords.size(); i++) {
                CSVRecord csvRecord = csvRecords.get(i);
                int rowNumber = i +2;
                try {
                    processRow(csvRecord);
                    imported++;
                }
                catch (Exception e) {
                    failures.add(new FailureDetailDto(rowNumber, e.getMessage()));
                }
            }

            }
        return new ImportSummaryDto(totalRows, imported, failures.size(), failures);
    }

    public void exportStudentToCsv(PrintWriter printWriter) throws IOException {
        try (CSVPrinter csvPrinter = new CSVPrinter(printWriter,
                CSVFormat.DEFAULT.builder()
                        .setHeader("firstName", "lastName", "email", "age", "course")
                        .build())) {
            List<Student> students = studentRepository.findAll();

            for (Student student : students) {
                csvPrinter.printRecord(
                        student.getFirstName(),
                        student.getLastName(),
                        student.getEmail(),
                        student.getAge(),
                        student.getCourse()
                );
            }
        }
        catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Failed to generate CSV file");
        }
    }

    public StudentResponseDto getStudentById(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
        return studentMapper.toStudentResponseDto(student);
    }

    public Page<StudentResponseDto> getAllStudents(Pageable pageable) {
        Page<Student> studentPage = studentRepository.findAll(pageable);
        return studentPage.map(studentMapper::toStudentResponseDto);
    }

    private void processRow(CSVRecord record) {
        String email = record.get("email");

        if (studentRepository.existsByEmail(email)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }
        Student student = studentMapper.toStudent(record);
        studentRepository.save(student);
    }

}
