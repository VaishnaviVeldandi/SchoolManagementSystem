package com.codegnan.service;


import com.codegnan.dto.request.MarkRequest;
import com.codegnan.dto.request.MarkUpdateRequest;
import com.codegnan.dto.response.MarkResponse;
import com.codegnan.entity.Mark;


import java.util.List;


public interface MarkService {


    List<MarkResponse> getAllMarks(Integer studentId, Integer subjectId,
                                  Integer examId, Integer minScore);


    MarkResponse getMarkById(Integer markId);


    MarkResponse createMark(MarkRequest request);


    MarkResponse updateMark(Integer markId, MarkUpdateRequest request);


    void deleteMark(Integer markId);


    Mark findMarkOrThrow(Integer markId);
}



