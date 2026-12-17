package org.example.springboot.repository;

import org.example.springboot.entity.Students;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Students, Long> {
    Optional<Students> findByIdAndDeletedIsFalse(Long id);
    List<Students> findByDeletedIsFalse();
}
