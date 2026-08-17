package com.students.studentmanagement.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.students.studentmanagement.dto.StudentDTO;
import com.students.studentmanagement.model.Students;
import com.students.studentmanagement.repository.StudentRepository;
import com.students.studentmanagement.service.StudentService;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper mapper;

    public StudentServiceImpl(
            StudentRepository studentRepository,
            ModelMapper mapper) {

        this.studentRepository = studentRepository;
        this.mapper = mapper;
    }

    @Override
    public boolean existsByEmailIgnoreCase(String email) {

        return studentRepository
                .existsByEmailIgnoreCase(email);
    }

    @Override
    public StudentDTO createStudent(
            StudentDTO studentDTO) {

        Students student =
                mapper.map(
                        studentDTO,
                        Students.class
                );

        Students savedStudent =
                studentRepository.save(student);

        return mapper.map(
                savedStudent,
                StudentDTO.class
        );
    }

    @Override
    @Transactional(readOnly = true)
    public Page<StudentDTO> getStudents(
            int page,
            int size) {

        PageRequest pageRequest =
                PageRequest.of(
                        page,
                        size,
                        Sort.by(
                                Sort.Direction.ASC,
                                "id"
                        )
                );

        return studentRepository
                .findByActiveTrue(pageRequest)
                .map(student ->
                        mapper.map(
                                student,
                                StudentDTO.class
                        )
                );
    }

    @Override
    @Transactional(readOnly = true)
    public StudentDTO getStudentById(Long id) {

        Students student =
                studentRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "No student found with id: "
                                                + id
                                )
                        );

        return mapper.map(
                student,
                StudentDTO.class
        );
    }

    @Override
    public boolean existsByEmailIgnoreCaseAndIdNot(
            String email,
            Long id) {

        return studentRepository
                .existsByEmailIgnoreCaseAndIdNot(
                        email,
                        id
                );
    }

    @Override
    public StudentDTO updateStudent(
            Long id,
            StudentDTO studentDTO) {

        Students student =
                studentRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "No student found with id: "
                                                + id
                                )
                        );

        mapper.map(
                studentDTO,
                student
        );

        Students updatedStudent =
                studentRepository.save(student);

        return mapper.map(
                updatedStudent,
                StudentDTO.class
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentDTO> getAllStudents() {

        return studentRepository
                .findByActiveTrue()
                .stream()
                .map(student ->
                        mapper.map(
                                student,
                                StudentDTO.class
                        )
                )
                .collect(Collectors.toList());
    }

    @Override
    public void deleteStudent(Long id) {

        Students student =
                studentRepository
                        .findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "No student found with id: "
                                                + id
                                )
                        );
        studentRepository.delete(student);
    }
}