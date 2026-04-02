package com.zwx.tunnel.controller;

import com.zwx.tunnel.common.result.Result;
import com.zwx.tunnel.dto.AIAnomalyDTO;
import com.zwx.tunnel.dto.AIPredictDTO;
import com.zwx.tunnel.service.AiService;
import com.zwx.tunnel.vo.AIResultVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/ai")
public class AIController {

    @Autowired
    private AiService aiService;

    @PostMapping("/predict")
    public Result<AIResultVO> predict(@RequestBody AIPredictDTO dto) {
        Map<String, Object> request = new HashMap<>();
        request.put("value", dto.getValue());
        Object result = aiService.predict(request);
        return Result.success(toAIResultVO(result));
    }

    @PostMapping("/anomaly-detect")
    public Result<AIResultVO> anomalyDetect(@RequestBody AIAnomalyDTO dto) {
        Map<String, Object> request = new HashMap<>();
        request.put("temperature", dto.getTemperature());
        request.put("humidity", dto.getHumidity());
        request.put("co", dto.getCo());
        Object result = aiService.anomalyDetect(request);
        return Result.success(toAIResultVO(result));
    }

    private AIResultVO toAIResultVO(Object result) {
        AIResultVO vo = new AIResultVO();
        if (result instanceof Map<?, ?> map) {
            vo.setAnomaly(parseBoolean(map.get("anomaly")));
            if (vo.getAnomaly() == null) {
                vo.setAnomaly(parseBoolean(map.get("anomalyFlag")));
            }

            vo.setPrediction(parseDouble(map.get("prediction")));
            if (vo.getPrediction() == null) {
                vo.setPrediction(parseDouble(map.get("predictedCo")));
            }
            if (vo.getPrediction() == null) {
                vo.setPrediction(parseDouble(map.get("value")));
            }
        } else {
            vo.setPrediction(parseDouble(result));
        }
        return vo;
    }

    private Boolean parseBoolean(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Boolean b) {
            return b;
        }
        if (value instanceof Number n) {
            return n.intValue() != 0;
        }
        String str = String.valueOf(value);
        if ("true".equalsIgnoreCase(str) || "1".equals(str)) {
            return true;
        }
        if ("false".equalsIgnoreCase(str) || "0".equals(str)) {
            return false;
        }
        return null;
    }

    private Double parseDouble(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof Number n) {
            return n.doubleValue();
        }
        try {
            return Double.parseDouble(String.valueOf(value));
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
