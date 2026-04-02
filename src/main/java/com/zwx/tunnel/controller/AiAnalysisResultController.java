package com.zwx.tunnel.controller;

import com.zwx.tunnel.common.result.Result;
import com.zwx.tunnel.entity.AiAnalysisResult;
import com.zwx.tunnel.service.AiAnalysisResultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ai-result")
public class AiAnalysisResultController {

    @Autowired
    private AiAnalysisResultService aiAnalysisResultService;

    @GetMapping("/list")
    public Result<List<AiAnalysisResult>> listAll() {
        return Result.success(aiAnalysisResultService.listAll());
    }

    @GetMapping("/{id}")
    public Result<AiAnalysisResult> getById(@PathVariable Long id) {
        return Result.success(aiAnalysisResultService.getById(id));
    }

    @PostMapping
    public Result<AiAnalysisResult> create(@RequestBody AiAnalysisResult result) {
        return Result.success(aiAnalysisResultService.create(result));
    }

    @PutMapping("/{id}")
    public Result<AiAnalysisResult> update(@PathVariable Long id, @RequestBody AiAnalysisResult result) {
        return Result.success(aiAnalysisResultService.update(id, result));
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        aiAnalysisResultService.delete(id);
        return Result.success();
    }
}
