package com.example.midterm.service;

import com.example.midterm.entity.Teacher;
import com.example.midterm.repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherService {

    private final TeacherRepository teacherRepository;

    // Конструктор для внедрения репозитория
    public TeacherService(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    // CREATE
    public Teacher addTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    // READ - получить всех
    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    // READ - по id
    public Teacher getTeacherById(Long id) {
        return teacherRepository.findById(id).orElse(null);
    }

    // UPDATE
    public Teacher updateTeacher(Long id, Teacher newData) {
        Teacher existing = teacherRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(newData.getName());
            existing.setEmail(newData.getEmail());
            return teacherRepository.save(existing);
        }
        return null;
    }

    // DELETE
    public void deleteTeacher(Long id) {
        teacherRepository.deleteById(id);
    }
}
