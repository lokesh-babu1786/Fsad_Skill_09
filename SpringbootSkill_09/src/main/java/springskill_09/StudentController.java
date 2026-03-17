package springskill_09;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable String id) {

        long studentId;

        try {
            studentId = Long.parseLong(id);
        } catch (NumberFormatException e) {
            throw new InvalidInputException(
                "Invalid input: '" + id + "' is not a valid student ID. Please provide a number."
            );
        }

        if (studentId == 1) {
            Student student = new Student(1L, "Lokesh  Babu", "Btech-Cse");
            return ResponseEntity.ok(student);
        }

        throw new StudentNotFoundException("Student not found with ID: " + studentId);
    }
}