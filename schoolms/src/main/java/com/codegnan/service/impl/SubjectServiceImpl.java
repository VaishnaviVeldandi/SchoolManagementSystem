package com.codegnan.service.impl;

import com.codegnan.constants.ErrorCodes;
import com.codegnan.dto.request.SubjectRequest;
import com.codegnan.dto.response.SubjectResponse;
import com.codegnan.entity.Subject;
import com.codegnan.exceptions.ResourceConflictException;
import com.codegnan.exceptions.ResourceNotFoundException;
import com.codegnan.repository.MarkRepository;
import com.codegnan.repository.SubjectRepository;
import com.codegnan.service.SubjectService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository subjectRepository;
    private final MarkRepository markRepository;

    public SubjectServiceImpl(SubjectRepository subjectRepository,
                             MarkRepository markRepository) {
        this.subjectRepository = subjectRepository;
        this.markRepository = markRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<SubjectResponse> getAllSubjects() {
        return subjectRepository.findAll()
                .stream()
                .map(this::toSubjectResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public SubjectResponse getSubjectById(Integer subjectId) {
        return toSubjectResponse(findSubjectOrThrow(subjectId));
    }

    @Override
    @Transactional
    public SubjectResponse createSubject(SubjectRequest request) {
        Subject subject = new Subject();
        subject.setSubjectName(request.getSubjectName().trim());
        Subject saved = subjectRepository.save(subject);
        return toSubjectResponse(saved);
    }

    @Override
    @Transactional
    public SubjectResponse updateSubject(Integer subjectId, SubjectRequest request) {
        Subject subject = findSubjectOrThrow(subjectId);
        subject.setSubjectName(request.getSubjectName().trim());
        Subject updated = subjectRepository.save(subject);
        return toSubjectResponse(updated);
    }

    @Override
    @Transactional
    public void deleteSubject(Integer subjectId) {
        Subject subject = findSubjectOrThrow(subjectId);

        long markCount = markRepository.countBySubjectSubjectId(subjectId);
        if (markCount > 0) {
            throw new ResourceConflictException(
                    ErrorCodes.SUBJECT_HAS_MARKS,
                    "Cannot delete Subject with ID " + subjectId +
                            " — it has " + markCount + " associated mark record(s). " +
                            "Remove all marks for this subject first.");
        }

        subjectRepository.delete(subject);
    }

    @Override
    public Subject findSubjectOrThrow(Integer subjectId) {
        return subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        ErrorCodes.SUBJECT_NOT_FOUND,
                        "Subject with ID " + subjectId + " does not exist."));
    }

    private SubjectResponse toSubjectResponse(Subject subject) {
        return new SubjectResponse(subject.getSubjectId(), subject.getSubjectName());
    }
}


