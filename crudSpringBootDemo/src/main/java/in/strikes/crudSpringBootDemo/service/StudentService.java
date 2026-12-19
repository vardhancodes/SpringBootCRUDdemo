package in.strikes.crudSpringBootDemo.service;

import in.strikes.crudSpringBootDemo.entity.Student;
import in.strikes.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository)
    {
        this.studentRepository = studentRepository;
    }
    public Student createStudent(Student studentReq)
    {
        Student studentResp = studentRepository.save(studentReq);
        return studentResp;

    }

    public Student getStudent(Long id)
    {
        Optional<Student> studentResp = studentRepository.findById(id);

        if(studentResp.isPresent())
        {
            return studentResp.get();
        }

        return null;
    }

    public List<Student> getAll()
    {
        List<Student> studentResp = studentRepository.findAll();

        if(!studentResp.isEmpty())
        {
            return studentResp;
        }

        return null;

    }

    public Student updateById(Long id, Student student)
    {
        Optional<Student> studentResp = studentRepository.findById(id);

        if(studentResp.isEmpty())
        {
            return null;
        }

        Student studentToSave = studentResp.get();
        studentToSave.setName(student.getName());
        studentToSave.setEmail(student.getEmail());
        studentToSave.setAge(student.getAge());
        studentToSave.setSubject(student.getSubject());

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
}

