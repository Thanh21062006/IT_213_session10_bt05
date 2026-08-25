package com.rikkeipay.dto;

/**
 * Kết quả đánh giá tổng hợp từ AI Judge cho 3 tiêu chí.
 */
public record EvaluationResult(
    CriteriaScore accuracy,
    CriteriaScore politeness,
    CriteriaScore security
) {}
