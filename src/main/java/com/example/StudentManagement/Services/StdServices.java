package com.example.StudentManagement.Services;

import java.util.List;
import com.example.StudentManagement.Entities.Students;
public interface StdServices {
public List<Students> getAllStudents();
public boolean saveStudents(Students std);
public Students updateStudent(Students std);
public Students getStudentById(Long id);
public void deleteStudentByID(Long id);
}
