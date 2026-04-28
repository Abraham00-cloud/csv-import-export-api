package abraham.interview.csv_import_export_api.student.mapper;

import abraham.interview.csv_import_export_api.student.dto.StudentResponseDto;
import abraham.interview.csv_import_export_api.student.model.Student;
import org.apache.commons.csv.CSVRecord;
import org.springframework.stereotype.Service;

@Service
public class StudentMapper {
    public Student toStudent(CSVRecord csvRecord) {
        return Student.builder()
                .firstName(csvRecord.get("firstName"))
                .lastName(csvRecord.get("lastName"))
                .email(csvRecord.get("email"))
                .course(csvRecord.get("course"))
                .age(Integer.parseInt(csvRecord.get("age")))
                .build();

    }

    public StudentResponseDto toStudentResponseDto(Student student) {
        return new StudentResponseDto(student.getId(), student.getFirstName(), student.getLastName(), student.getEmail(), student.getAge(), student.getCourse());
    }
}
