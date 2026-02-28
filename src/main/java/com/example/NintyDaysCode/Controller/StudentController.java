package com.example.NintyDaysCode.Controller;

import com.example.NintyDaysCode.Response.StudentResponse;
import com.example.NintyDaysCode.Service.StudentService;
import jakarta.servlet.http.HttpServlet;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

  private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
   @GetMapping("/get")
  public ResponseEntity <List<StudentResponse>>getAllStudent(){
        return ResponseEntity.status(HttpStatus.OK).body( studentService.getAllStudent());
  }
  @GetMapping("/get/{id}")
  public ResponseEntity<StudentResponse>studentById(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(studentService.getById(id));
  }
  @PutMapping("/update/{id}")
  public ResponseEntity<StudentResponse>updateStudent(@PathVariable Long id, @RequestBody @Valid StudentResponse studentResponse){
        return ResponseEntity.status(HttpStatus.OK).body(studentService.updateStudent(id,studentResponse));
  }
  @PostMapping("/add")
  public ResponseEntity<StudentResponse>addStudent(@RequestBody @Valid  StudentResponse studentResponse){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.addStudent(studentResponse));
  }
  @DeleteMapping("/delete/{id}")
  public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
      studentService.deleteStudent(id);
      return ResponseEntity.noContent().build();
  }
}
