package com.zwx.tunnel.service.impl;

import com.zwx.tunnel.entity.AiAnalysisResult;
import com.zwx.tunnel.repository.AiAnalysisResultRepository;
import com.zwx.tunnel.service.AiAnalysisResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AiAnalysisResultServiceImpl implements AiAnalysisResultService {

    @Autowired
    private AiAnalysisResultRepository aiAnalysisResultRepository;

    @Override
    public List<AiAnalysisResult> listAll() {
        return aiAnalysisResultRepository.findAll();
    }

    @Override
    public AiAnalysisResult getById(Long id) {
        return aiAnalysisResultRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("AiAnalysisResult not found: " + id));
    }

    @Override
    public AiAnalysisResult create(AiAnalysisResult result) {
        return aiAnalysisResultRepository.save(result);
    }

    @Override
    public AiAnalysisResult update(Long id, AiAnalysisResult result) {
        AiAnalysisResult existing = aiAnalysisResultRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("AiAnalysisResult not found: " + id));

        existing.setSensorDataId(result.getSensorDataId());
        existing.setAnomalyFlag(result.getAnomalyFlag());
        existing.setRiskLevel(result.getRiskLevel());
        existing.setPredictedCo(result.getPredictedCo());
        existing.setAnalysisTime(result.getAnalysisTime());

        return aiAnalysisResultRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        AiAnalysisResult existing = aiAnalysisResultRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("AiAnalysisResult not found: " + id));
        aiAnalysisResultRepository.delete(existing);
    }

    @Override
    public AiAnalysisResult saveResult(AiAnalysisResult result) {
        return aiAnalysisResultRepository.save(result);
    }
}
