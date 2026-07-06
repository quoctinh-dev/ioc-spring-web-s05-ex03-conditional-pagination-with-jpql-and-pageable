package com.rikkei.coursemanagementsystem.repositories;

import com.rikkei.coursemanagementsystem.enums.CourseStatus;
import com.rikkei.coursemanagementsystem.models.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    @Query("""
            SELECT c
            FROM Course c
            WHERE c.status = :status
            """)
    Page<Course> findAllByStatus(
            @Param("status") CourseStatus status,
            Pageable pageable
    );
}