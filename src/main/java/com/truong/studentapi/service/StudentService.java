package com.truong.studentapi.service;

import com.truong.studentapi.entity.Student;
import com.truong.studentapi.exception.StudentNotFoundException;
import com.truong.studentapi.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    public Student searchById(Long id){
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

    }

    public Student addStudent(Student student){
        return studentRepository.save(student);
    }

    public List<Student> getAllStudent(){
        return studentRepository.findAll();
    }

    public Student updateStudent(Long id, Student newData){
        return studentRepository.findById(id).map(student -> {
                    student.setName(newData.getName());
                    student.setAge(newData.getAge());
                    return studentRepository.save(student);
                }
        ).orElseThrow(() -> new StudentNotFoundException(id));
    }
    public void deleteStudent(Long id){
        Student student = studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException(id));

        studentRepository.delete(student);


    }

}
