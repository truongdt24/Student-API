package com.truong.studentapi.exception;

public class StudentNotFoundException extends RuntimeException{
    public StudentNotFoundException(Long id) {
        super("Không tìm thấy sinh viên id: " + id);
    }
}
