package com.codegnan.service.impl;

import com.codegnan.dto.response.analytics.*;
import com.codegnan.entity.Mark;
import com.codegnan.exceptions.ResourceNotFoundException;
import com.codegnan.repository.*;
import com.codegnan.service.PerformanceService;

import org.springframework.stereotype.Service;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class PerformanceServiceImpl implements PerformanceService {

    private static final Logger log = LoggerFactory.getLogger(PerformanceServiceImpl.class);

    private final StudentRepository studentRepository;
    private final ExamRepository examRepository;
    private final MarkRepository marksRepository;

    public PerformanceServiceImpl(StudentRepository studentRepository,
                                  ExamRepository examRepository,
                                  MarkRepository marksRepository) {
        this.studentRepository = studentRepository;
        this.examRepository = examRepository;
        this.marksRepository = marksRepository;
    }

    @Override
    public StudentFullPerformanceResponse getFullPerformanceReport(Integer studentId) {

        if (!studentRepository.existsById(studentId)) {
            throw new ResourceNotFoundException("Student not found with ID: " + studentId);
        }

        return new StudentFullPerformanceResponse();
    }

    @Override
    public StudentExamScoresResponse getStudentPerformanceInExam(Integer studentId, Integer examId) {

        if (!studentRepository.existsById(studentId)) {
            throw new ResourceNotFoundException("Student not found with ID: " + studentId);
        }

        if (!examRepository.existsById(examId)) {
            throw new ResourceNotFoundException("Exam not found with ID: " + examId);
        }

        return new StudentExamScoresResponse();
    }

    @Override
    public List<SubjectAverageResponse> getSubjectAverages() {

        List<Object[]> data = marksRepository.findSubjectAggregates();
        List<SubjectAverageResponse> response = new ArrayList<>();

        for (Object[] obj : data) {
            SubjectAverageResponse res = new SubjectAverageResponse();

            res.setSubjectId((Integer) obj[0]);
            res.setSubjectName((String) obj[1]);
            res.setAverageScore((Double) obj[2]);
            res.setTotalMarksRecorded((Long) obj[3]);
            res.setHighestScore((Integer) obj[4]);
            res.setLowestScore((Integer) obj[5]);

            response.add(res);
        }

        return response;
    }

    @Override
    public List<TopPerformerResponse> getTopPerformers(Integer limit, Integer examId) {

        if (limit == null) {
            limit = 5;
        }

        Pageable pageable = PageRequest.of(0, limit);

        List<Mark> marks = marksRepository.findTopPerformers(examId, pageable);
        List<TopPerformerResponse> response = new ArrayList<>();

        int rank = 1;

        for (Mark m : marks) {

            TopPerformerResponse res = new TopPerformerResponse();

            res.setRank(rank++);

            TopPerformerResponse.StudentRef studentRef =
                    new TopPerformerResponse.StudentRef(
                            m.getStudent().getStudentId(),
                            m.getStudent().getFirstName() + " " + m.getStudent().getLastName()
                    );

            TopPerformerResponse.ExamRef examRef =
                    new TopPerformerResponse.ExamRef(
                            m.getExam().getExamName()
                    );

            TopPerformerResponse.SubjectRef subjectRef =
                    new TopPerformerResponse.SubjectRef(
                            m.getSubject().getSubjectName()
                    );

            res.setStudent(studentRef);
            res.setExam(examRef);
            res.setSubject(subjectRef);
            res.setHighestScore(m.getScore());

            response.add(res);
        }

        return response;
    }

    @Override
    public PassFailReportResponse getPassFailReport(Integer examId, Integer passThreshold) {

        if (!examRepository.existsById(examId)) {
            throw new ResourceNotFoundException("Exam not found with ID: " + examId);
        }

        if (passThreshold == null) {
            passThreshold = 70;
        }

        return new PassFailReportResponse();
    }
}

