package com.chatbot.microservice.aggregator;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class ResponseAggregator {

    public Map<String, Object> aggregateMultipleResponses(List<Map<String, Object>> responses) {
        Map<String, Object> aggregated = new HashMap<>();
        aggregated.put("timestamp", LocalDateTime.now());
        aggregated.put("responseCount", responses.size());
        aggregated.put("responses", responses);
        return aggregated;
    }

    public <T> Map<String, Object> aggregateWithMetadata(T data, Map<String, Object> metadata) {
        Map<String, Object> result = new HashMap<>();
        result.put("data", data);
        result.put("metadata", metadata);
        result.put("aggregatedAt", LocalDateTime.now());
        return result;
    }
}
