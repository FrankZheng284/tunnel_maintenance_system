package com.zwx.tunnel.service;

import java.util.Map;

public interface AiService {

    Object predict(Map<String, Object> request);

    Object anomalyDetect(Map<String, Object> request);
}
