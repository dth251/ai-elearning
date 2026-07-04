package re.edu.ai_elearning.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import re.edu.ai_elearning.entity.Course;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

    @Query("SELECT c FROM Course c WHERE c.isVisible = true ORDER BY c.createdAt DESC")
    Page<Course> findAllVisible(Pageable pageable);

    @Query("SELECT c FROM Course c ORDER BY c.createdAt DESC")
    Page<Course> findAllCourses(Pageable pageable);

    @Query("SELECT c FROM Course c WHERE c.createdBy.id = :userId ORDER BY c.createdAt DESC")
    List<Course> findByCreatedBy(@Param("userId") Long userId);

    @Query("SELECT c FROM Course c WHERE c.isVisible = true AND LOWER(c.title) LIKE LOWER(CONCAT('%', :keyword, '%')) ORDER BY c.createdAt DESC")
    Page<Course> searchByTitle(@Param("keyword") String keyword, Pageable pageable);

    @Query("SELECT COUNT(c) FROM Course c")
    long countTotalCourses();
}
