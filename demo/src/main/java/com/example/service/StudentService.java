package com.example.service;

import com.example.entity.AbilityProfile;
import com.example.entity.Student;
import com.example.repository.AbilityProfileRepository;
import com.example.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private AbilityProfileRepository abilityProfileRepository;

    public List<Student> findAll() { return studentRepository.findAll(); }

    public Optional<Student> findById(Long id) { return studentRepository.findById(id); }

    public Student save(Student s) { return studentRepository.save(s); }

    public void delete(Long id) { studentRepository.deleteById(id); }

    public AbilityProfile updateProfile(Long studentId, AbilityProfile profile) {
        Optional<Student> os = studentRepository.findById(studentId);
        if (!os.isPresent()) return null;
        Student s = os.get();
        if (profile.getId() == null) {
            profile = abilityProfileRepository.save(profile);
        }
        s.setAbilityProfile(profile);
        studentRepository.save(s);
        return profile;
    }
}
