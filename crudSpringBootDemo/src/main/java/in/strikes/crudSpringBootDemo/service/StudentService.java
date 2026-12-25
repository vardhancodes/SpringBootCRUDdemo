package in.strikes.crudSpringBootDemo.service;

import in.strikes.crudSpringBootDemo.dto.StudentRequestDto;
import in.strikes.crudSpringBootDemo.dto.StudentResponseDto;
import in.strikes.crudSpringBootDemo.entity.Student;
import in.strikes.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository)
    {
        this.studentRepository = studentRepository;
    }

    public StudentResponseDto createStudent(StudentRequestDto studentReq)
    {
       Student student = mapToEntity(studentReq);
       student.setCreatedAt(LocalDateTime.now());
       student.setUpdatedAt(LocalDateTime.now());
       Student studentResp = studentRepository.save(student);

       return mapToDto(studentResp);
    }

    public Student getStudent(Long id)
    {
        Optional<Student> studentResp = studentRepository.findByIdAndDeletedIsFalse(id);

        if(studentResp.isPresent())
        {
            return studentResp.get();
        }

        return null;
    }

    public List<Student> getAll()
    {
        List<Student> studentResp = studentRepository.findByDeletedIsFalse();

        if(!studentResp.isEmpty())
        {
            return studentResp;
        }

        return null;

    }

    public Student updateById(Long id, Student student)
    {
        Optional<Student> studentResp = studentRepository.findByIdAndDeletedIsFalse(id);

        if(studentResp.isEmpty())
        {
            return null;
        }

        Student studentToSave = studentResp.get();
        studentToSave.setName(student.getName());
        studentToSave.setEmail(student.getEmail());
        studentToSave.setAge(student.getAge());
        studentToSave.setSubject(student.getSubject());
        studentToSave.setDeleted(false);
        return studentRepository.save(studentToSave);

    }

    public Student deleteById(Long id)
    {
        Optional<Student> studentResp = studentRepository.findById(id);
        if(studentResp.isEmpty())
        {
            return null;
        }
        Student deleted = studentResp.get();
        studentRepository.deleteById(id);

        return deleted;


    }

    public Boolean deleteStudentSoftly(Long id)
    {
        Optional<Student> existingStudent =  studentRepository.findByIdAndDeletedIsFalse(id);

        if(existingStudent.isEmpty())
        {
            return false;
        }

        Student studentToSave = existingStudent.get();

        studentToSave.setDeleted(true);

        studentRepository.save(studentToSave);

        return true;
    }

    private StudentResponseDto mapToDto(Student student)
    {
        StudentResponseDto studentResponseDto = new StudentResponseDto();
        studentResponseDto.setName(student.getName());
        studentResponseDto.setEmail(student.getEmail());
        studentResponseDto.setId(student.getId());
        studentResponseDto.setAge(student.getAge());
        studentResponseDto.setRollNo(student.getRollNo());
        studentResponseDto.setMessage("Student saved Successfully");
        studentResponseDto.setCreatedAt(student.getCreatedAt());
        studentResponseDto.setUpdatedAt(student.getUpdatedAt());

        return studentResponseDto;



    }

    private Student mapToEntity(StudentRequestDto studentRequestDto)
    {
        Student student = new Student();
        student.setName(studentRequestDto.getName());
        student.setAge(studentRequestDto.getAge());
        student.setSubject(studentRequestDto.getSubject());
        student.setEmail(studentRequestDto.getEmail());
        student.setRollNo(studentRequestDto.getRollNo());

        student.setDeleted(false);

        return student;
    }
}

