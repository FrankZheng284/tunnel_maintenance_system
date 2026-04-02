package com.zwx.tunnel.service;

import com.zwx.tunnel.entity.AiAnalysisResult;

import java.util.List;

public interface AiAnalysisResultService {

    List<AiAnalysisResult> listAll();

    AiAnalysisResult getById(Long id);

    AiAnalysisResult create(AiAnalysisResult result);

    AiAnalysisResult update(Long id, AiAnalysisResult result);

    void delete(Long id);

    AiAnalysisResult saveResult(AiAnalysisResult result);
}
