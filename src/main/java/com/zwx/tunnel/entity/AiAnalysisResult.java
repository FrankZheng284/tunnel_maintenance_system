package com.zwx.tunnel.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "ai_analysis_result")
public class AiAnalysisResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long sensorDataId;

    private Integer anomalyFlag;

    private Integer riskLevel;

    private Double predictedCo;

    private LocalDateTime analysisTime;

}
