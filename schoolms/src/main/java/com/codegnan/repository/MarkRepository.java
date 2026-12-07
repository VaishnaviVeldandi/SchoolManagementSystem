package com.codegnan.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.codegnan.entity.Mark;

public interface MarkRepository extends JpaRepository<Mark, Integer> {

    // Fetch single mark with full details
    @Query("SELECT m FROM Mark m JOIN FETCH m.student JOIN FETCH m.subject JOIN FETCH m.exam " +
           "WHERE m.markId = :id")
    Optional<Mark> findByIdWithDetails(@Param("id") Integer id);

    // Filtered list
    @Query("SELECT m FROM Mark m JOIN FETCH m.student JOIN FETCH m.subject JOIN FETCH m.exam " +
           "WHERE (:studentId IS NULL OR m.student.studentId = :studentId) " +
           "AND (:subjectId IS NULL OR m.subject.subjectId = :subjectId) " +
           "AND (:examId IS NULL OR m.exam.examId = :examId) " +
           "AND (:minScore IS NULL OR m.score >= :minScore)")
    List<Mark> findWithFilters(@Param("studentId") Integer studentId,
                               @Param("subjectId") Integer subjectId,
                               @Param("examId") Integer examId,
                               @Param("minScore") Integer minScore);

    // Duplicate check
    boolean existsByStudentStudentIdAndSubjectSubjectIdAndExamExamId(
            Integer studentId, Integer subjectId, Integer examId);

    // Referential integrity
    long countByStudentStudentId(Integer studentId);
    long countBySubjectSubjectId(Integer subjectId);
    long countByExamExamId(Integer examId);

    // Student analytics (all exams)
    @Query("SELECT m FROM Mark m JOIN FETCH m.subject JOIN FETCH m.exam " +
           "WHERE m.student.studentId = :studentId " +
           "ORDER BY m.exam.examDate ASC, m.subject.subjectName ASC")
    List<Mark> findByStudentIdWithDetails(@Param("studentId") Integer studentId);

    // Student + exam
    @Query("SELECT m FROM Mark m JOIN FETCH m.subject " +
           "WHERE m.student.studentId = :studentId AND m.exam.examId = :examId")
    List<Mark> findByStudentIdAndExamId(@Param("studentId") Integer studentId,
                                        @Param("examId") Integer examId);

    // Exam details
    @Query("SELECT m FROM Mark m JOIN FETCH m.student JOIN FETCH m.subject " +
           "WHERE m.exam.examId = :examId " +
           "ORDER BY m.student.studentId ASC")
    List<Mark> findByExamIdWithDetails(@Param("examId") Integer examId);

    // Subject aggregates
    @Query("SELECT m.subject.subjectId, m.subject.subjectName, " +
           "AVG(m.score), COUNT(m), MAX(m.score), MIN(m.score) " +
           "FROM Mark m " +
           "GROUP BY m.subject.subjectId, m.subject.subjectName " +
           "ORDER BY m.subject.subjectName ASC")
    List<Object[]> findSubjectAggregates();

    // Top performers
    @Query("SELECT m FROM Mark m JOIN FETCH m.student JOIN FETCH m.subject JOIN FETCH m.exam " +
           "WHERE (:examId IS NULL OR m.exam.examId = :examId) " +
           "ORDER BY m.score DESC")
    List<Mark> findTopPerformers(@Param("examId") Integer examId, Pageable pageable);

    // Leaderboard
    @Query("SELECT m.student.studentId, m.student.firstName, m.student.lastName, " +
           "SUM(m.score), COUNT(m) " +
           "FROM Mark m " +
           "WHERE m.exam.examId = :examId " +
           "GROUP BY m.student.studentId, m.student.firstName, m.student.lastName " +
           "ORDER BY SUM(m.score) DESC")
    List<Object[]> findLeaderboardByExamId(@Param("examId") Integer examId);

    // Exam summary
    @Query("SELECT m.exam.examId, m.exam.examName, m.exam.examDate, " +
           "SUM(m.score), COUNT(DISTINCT m.student.studentId) " +
           "FROM Mark m " +
           "GROUP BY m.exam.examId, m.exam.examName, m.exam.examDate " +
           "HAVING SUM(m.score) >= :minTotalScore " +
           "ORDER BY SUM(m.score) DESC")
    List<Object[]> findExamSummary(@Param("minTotalScore") Integer minTotalScore);

    // Subject averages for student
    @Query("SELECT m.subject.subjectName, AVG(m.score) " +
           "FROM Mark m " +
           "WHERE m.student.studentId = :studentId " +
           "AND (:examId IS NULL OR m.exam.examId = :examId) " +
           "GROUP BY m.subject.subjectId, m.subject.subjectName " +
           "ORDER BY m.subject.subjectName ASC")
    List<Object[]> findSubjectAveragesForStudent(@Param("studentId") Integer studentId,
                                                  @Param("examId") Integer examId);

    // Student trend
    @Query("SELECT m FROM Mark m JOIN FETCH m.exam JOIN FETCH m.subject " +
           "WHERE m.student.studentId = :studentId " +
           "AND (:subjectId IS NULL OR m.subject.subjectId = :subjectId) " +
           "ORDER BY m.exam.examDate ASC")
    List<Mark> findStudentTrend(@Param("studentId") Integer studentId,
                                @Param("subjectId") Integer subjectId);
}