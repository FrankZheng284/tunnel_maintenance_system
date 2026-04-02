package com.zwx.tunnel.service.impl;

import com.zwx.tunnel.service.AiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class AiServiceImpl implements AiService {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${ai.service.predict-url:http://localhost:8000/predict}")
    private String predictUrl;

    @Value("${ai.service.anomaly-detect-url:http://localhost:8000/anomaly-detect}")
    private String anomalyDetectUrl;

    @Override
    public Object predict(Map<String, Object> request) {
        return restTemplate.postForObject(predictUrl, request, Object.class);
    }

    @Override
    public Object anomalyDetect(Map<String, Object> request) {
        return restTemplate.postForObject(anomalyDetectUrl, request, Object.class);
    }
}
