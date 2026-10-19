package com.Stundent.Management.App.Demo.repository;

import com.Stundent.Management.App.Demo.entity.Student;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

	boolean existsByEmail(String email);

	Optional<Student> findByEmail(String email);
}
