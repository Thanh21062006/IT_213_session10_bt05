package com.rikkeipay.dto;

/**
 * Payload Langfuse gửi đến Webhook khi có Trace mới được tạo.
 */
public record LangfuseWebhookPayload(
    String type,        // "trace.created"
    String traceId,
    String input,
    String output
) {}
