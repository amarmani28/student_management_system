package com.students.studentmanagement.repository;

import java.util.List;
import java.util.Optional;

import com.students.studentmanagement.model.Students;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface StudentRepository extends JpaRepository<Students, Long> {

	boolean existsByEmailIgnoreCase(String email);

	boolean existsByEmailIgnoreCaseAndIdNot(
			String email,
			Long id
	);

	Page<Students> findByActiveTrue(Pageable pageable);

	List<Students> findByActiveTrue();

	long countByActiveTrue();

	@EntityGraph(attributePaths = {
			"enrollments",
			"enrollments.course"
	})
	@Query("""
            select distinct s
            from Students s
            join s.enrollments e
            """)
	Page<Students> findEnrolledStudents(Pageable pageable);

	@Query("""
            select distinct s
            from Students s
            join fetch s.enrollments e
            join fetch e.course c
            where s.id = :id
            """)
	Optional<Students> findEnrolledStudentCourseDetails(
			@Param("id") Long id
	);
}