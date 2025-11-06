package com.chatbot.microservice.aggregator;

import com.chatbot.microservice.model.User;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class DataAggregator {

    public Map<String, Object> aggregateUserData(List<User> users) {
        Map<String, Object> aggregatedData = new HashMap<>();
        
        aggregatedData.put("totalUsers", users.size());
        aggregatedData.put("users", users);
        
        Map<String, Long> emailDomainCount = users.stream()
                .map(user -> user.getEmail().substring(user.getEmail().indexOf("@") + 1))
                .collect(Collectors.groupingBy(domain -> domain, Collectors.counting()));
        
        aggregatedData.put("emailDomainDistribution", emailDomainCount);
        
        return aggregatedData;
    }

    public Map<String, Object> aggregateUserStatistics(List<User> users) {
        Map<String, Object> statistics = new HashMap<>();
        
        statistics.put("count", users.size());
        statistics.put("usernames", users.stream()
                .map(User::getUsername)
                .collect(Collectors.toList()));
        
        return statistics;
    }

    public <T> Map<String, Object> aggregateGenericData(String dataType, List<T> data) {
        Map<String, Object> aggregatedData = new HashMap<>();
        aggregatedData.put("dataType", dataType);
        aggregatedData.put("count", data.size());
        aggregatedData.put("data", data);
        return aggregatedData;
    }
}
