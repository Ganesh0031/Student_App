package com.example.NintyDaysCode.Service.StudentImpl;

import com.example.NintyDaysCode.Entity.Student;
import com.example.NintyDaysCode.Repository.StudentRepository;
import com.example.NintyDaysCode.Response.StudentResponse;
import com.example.NintyDaysCode.Service.StudentService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentImpl implements StudentService {
    private final StudentRepository studentRepository;
    private  final ModelMapper modelMapper;

    public StudentImpl(StudentRepository studentRepository, ModelMapper modelMapper) {
        this.studentRepository = studentRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<StudentResponse> getAllStudent() {
       List<Student> student=studentRepository.findAll();
        return student.stream().map(
               student1 -> modelMapper.map(student1, StudentResponse.class)).collect(Collectors.toList());

    }

    @Override
    public StudentResponse getById(Long id) {
        Student student1=studentRepository.findById(id).orElseThrow(()->
                new RuntimeException("The user Not found"));
        return modelMapper.map(student1,StudentResponse.class);
    }

    @Override
    public StudentResponse addStudent(StudentResponse studentResponse) {
        Student student=modelMapper.map(studentResponse,Student.class);
        Student savedStudent=studentRepository.save(student);
        return modelMapper.map(savedStudent,StudentResponse.class);
    }

    @Override
    public StudentResponse updateStudent(Long id, StudentResponse studentResponse) {
         Student student=studentRepository.findById(id).orElseThrow(()-> new RuntimeException("not founded"));
        if(studentResponse.getName()!=null){
            student.setName(studentResponse.getName());
        }
        if(studentResponse.getAddress()!=null){
            student.setAddress(studentResponse.getAddress());
        }
        if(studentResponse.getEmail()!=null){
            student.setEmail(studentResponse.getEmail());
        }
        if(studentResponse.getMarks()!=0){
            student.setMarks(studentResponse.getMarks());
        }
        if(studentResponse.getStd()!=null){
            student.setStd(studentResponse.getStd());
        }
        Student updatedStudent = studentRepository.save(student);
        return modelMapper.map(updatedStudent,StudentResponse.class);
    }

    @Override
    public void deleteStudent(Long id) {
         Student student=studentRepository.findById(id).orElseThrow(()->new RuntimeException("The student not found"));
         studentRepository.deleteById(id);
    }
}
