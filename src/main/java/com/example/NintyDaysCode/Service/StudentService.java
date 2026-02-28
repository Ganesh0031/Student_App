package com.example.NintyDaysCode.Service;

import com.example.NintyDaysCode.Response.StudentResponse;

import java.util.List;

public interface StudentService {
     List<StudentResponse> getAllStudent();
     StudentResponse getById(Long id);
     StudentResponse addStudent(StudentResponse studentResponse);
     StudentResponse updateStudent(Long id,StudentResponse studentResponse);
     void deleteStudent(Long id);
}
