package com.example.StudentManagement.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.StudentManagement.Entities.Students;

public interface StdRepository extends JpaRepository<Students,Long>{

}
