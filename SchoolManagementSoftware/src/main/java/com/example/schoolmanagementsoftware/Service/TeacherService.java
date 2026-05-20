package com.example.schoolmanagementsoftware.Service;
import com.example.schoolmanagementsoftware.Api.ApiException;
import lombok.RequiredArgsConstructor;
import com.example.schoolmanagementsoftware.Model.TeacherModel;
import com.example.schoolmanagementsoftware.Repository.TeacherRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;

    public List<TeacherModel> getAllTeachers() {
        return teacherRepository.findAll();
    }

    public void addTeacher(TeacherModel teacher) {
        teacherRepository.save(teacher);
    }

    public void updateTeacher(Integer id, TeacherModel updatedTeacher) {
        TeacherModel teacher = teacherRepository.findTeacherModelById(id);
        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }
        teacher.setName(updatedTeacher.getName());
        teacher.setAge(updatedTeacher.getAge());
        teacher.setEmail(updatedTeacher.getEmail());
        teacher.setSalary(updatedTeacher.getSalary());
        teacherRepository.save(teacher);
    }

    public void deleteTeacher(Integer id) {
        TeacherModel teacher = teacherRepository.findTeacherModelById(id);
        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }
        teacherRepository.delete(teacher);
    }

    public TeacherModel getTeacherDetails(Integer id) {
        TeacherModel teacher = teacherRepository.findTeacherModelById(id);
        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }
        return teacher;
    }
}