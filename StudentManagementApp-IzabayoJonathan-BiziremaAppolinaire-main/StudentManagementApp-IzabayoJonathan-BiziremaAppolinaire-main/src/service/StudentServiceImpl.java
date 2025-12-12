package service;

import dao.StudentDAO;
import model.Student;

import java.util.List;

public class StudentServiceImpl implements StudentService {

    private StudentDAO dao = new StudentDAO();

    @Override
    public void addStudent(Student s) throws Exception {
        dao.insert(s);
    }

    @Override
    public List<Student> getAllStudents() throws Exception {
        return dao.getAll();
    }

    @Override
    public void updateStudent(Student s) throws Exception {
        dao.update(s);
    }

    @Override
    public void deleteStudent(int id) throws Exception {
        dao.delete(id);
    }
}
