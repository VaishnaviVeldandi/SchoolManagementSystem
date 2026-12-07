package com.codegnan.service;

import com.codegnan.dto.request.SubjectRequest;
import com.codegnan.dto.response.SubjectResponse;
import com.codegnan.entity.Subject;

import java.util.List;

public interface SubjectService {

    List<SubjectResponse> getAllSubjects();

    SubjectResponse getSubjectById(Integer subjectId);

    SubjectResponse createSubject(SubjectRequest request);

    SubjectResponse updateSubject(Integer subjectId, SubjectRequest request);

    void deleteSubject(Integer subjectId);

    Subject findSubjectOrThrow(Integer subjectId);
}

