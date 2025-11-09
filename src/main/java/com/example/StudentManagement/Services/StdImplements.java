package com.example.StudentManagement.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.StudentManagement.Entities.Students;
import com.example.StudentManagement.Repository.StdRepository;

@Service
public class StdImplements implements StdServices {
@Autowired
private StdRepository stdRepo;

@Override
public List<Students> getAllStudents() {
    return stdRepo.findAll();
}

@Override
public boolean saveStudents(Students std) {
   try{
    stdRepo.save(std);
    return true;
   }catch(Exception e){
    e.printStackTrace();
    return false;
   }
}

@Override
public Students updateStudent(Students std) {
    return stdRepo.save(std);
}

@Override
public Students getStudentById(Long id) {
    return stdRepo.findById(id).get();
}

@Override
public void deleteStudentByID(Long id) {
    stdRepo.deleteById(id);
}

}
