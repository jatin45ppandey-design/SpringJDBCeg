package com.jatin.SpringJDBCeg.service;

import com.jatin.SpringJDBCeg.model.Student;
import com.jatin.SpringJDBCeg.repository.StudentRepos;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService
{
    private StudentRepos repo;

    public StudentRepos getRepo() {
        return repo;
    }
    @Autowired
    public void setRepo(StudentRepos repo) {
        this.repo = repo;
    }

    public void addStudent(Student student)
    {
        repo.save(student);
    }

    public List<Student> getStudents(Student student)
    {
        return repo.findAll(student);

    }
}

