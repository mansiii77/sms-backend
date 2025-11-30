package com.rcoem.sms.application.services;

import com.rcoem.sms.application.dto.StudentDetails;
import com.rcoem.sms.application.mapper.StudentMapper;
import com.rcoem.sms.domain.entities.StudentInfo;
import com.rcoem.sms.domain.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private StudentMapper studentMapper;

    @Override
    public List<StudentDetails> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(studentMapper::toDto)
                .toList();
    }

    @Override
    public StudentDetails createStudent(StudentDetails studentDetails) {
        // Only generate id if not provided (so user registration can create a student with same id)
        if (studentDetails.getId() == null || studentDetails.getId().isBlank()) {
            String uid = "RCOEM" + UUID.randomUUID();
            studentDetails.setId(uid);
        }
        StudentInfo saved = studentRepository.save(studentMapper.toEntity(studentDetails));
        return studentMapper.toDto(saved);
    }

    @Override
    public StudentDetails getStudentById(String id) {
        Optional<StudentInfo> opt = studentRepository.findById(id);
        return opt.map(studentMapper::toDto).orElse(null);
    }

    @Override
    public StudentDetails updateStudentById(StudentDetails studentDetails) {
        StudentInfo saved = studentRepository.save(studentMapper.toEntity(studentDetails));
        return studentMapper.toDto(saved);
    }

    @Override
    public void deleteStudentById(StudentDetails studentDetails) {
        studentRepository.delete(studentMapper.toEntity(studentDetails));
    }

    @Override
    public StudentDetails addPointsToStudent(String id, int pointsToAdd) {
        StudentInfo info = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("student not found"));

        Integer current = info.getPoints();
        if (current == null) current = 0;
        int updated = current + pointsToAdd;
        info.setPoints(updated);

        StudentInfo saved = studentRepository.save(info);
        return studentMapper.toDto(saved);
    }
}
