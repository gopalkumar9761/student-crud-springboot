package org.example.springboot.service;

import org.example.springboot.entity.Students;
import org.example.springboot.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository=studentRepository;
    }

    //Create
    public Students studentReq(Students studentEntity) {
        studentEntity.setDeleted(false);
        return studentRepository.save(studentEntity);
    }

    //Get
    public Students getStudent(Long id) {
        Optional<Students> st = studentRepository.findByIdAndDeletedIsFalse(id);
        if(st.isEmpty()) {
            return null;
        }
        return st.get();
    }

    //Get All
    public List<Students> getStudents() {
        return studentRepository.findByDeletedIsFalse();
    }

    //Update
    public Students update(Long id, Students updatedStudent) {
        Optional<Students> existStudent = studentRepository.findByIdAndDeletedIsFalse(id);

        if(existStudent.isEmpty()) {
            return null;
        }
        else {
            Students studentToUpdate = existStudent.get();

            studentToUpdate.setCourse(updatedStudent.getCourse());
            studentToUpdate.setEmail(updatedStudent.getEmail());
            studentToUpdate.setRollNo(updatedStudent.getRollNo());
            studentToUpdate.setAge(updatedStudent.getAge());
            studentToUpdate.setName(updatedStudent.getName());
            studentToUpdate.setDeleted(false);

            return studentRepository.save(studentToUpdate);

        }
    }

    //Delete-Hard
    public Boolean delete(Long id) {
        Boolean studentExist = studentRepository.existsById(id);
        if(!studentExist) {
            return false;
        }
        else {
            studentRepository.deleteById(id);
            return true;
        }
    }

    //Delete-Soft
    public Boolean softDelete(Long id) {
        Optional<Students> studentExist = studentRepository.findByIdAndDeletedIsFalse(id);
        if(studentExist.isEmpty()) {
            return false;
        }
        Students studentToSave = studentExist.get();
        studentToSave.setDeleted(true);

        studentRepository.save(studentToSave);
        return true;
    }
}
