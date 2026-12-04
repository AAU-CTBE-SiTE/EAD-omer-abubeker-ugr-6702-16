package com.omer.aiqa;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component
public class QuestionParser {

    private static final Pattern ID_PATTERN = Pattern.compile(
            "(?:customer|id)\\s*(?:id|number|no\\.?)?\\s*#?\\s*(\\d{1,9})", Pattern.CASE_INSENSITIVE);

    private final ShopDataClient dataClient;

    public QuestionParser(ShopDataClient dataClient) {
        this.dataClient = dataClient;
    }

    public Long findCustomerId(String question) {
        Matcher matcher = ID_PATTERN.matcher(question);
        if (matcher.find()) {
            return Long.parseLong(matcher.group(1));
        }
        Set<String> words = new HashSet<>(Arrays.asList(question.toLowerCase().split("[^a-z0-9]+")));
        List<Long> matches = new ArrayList<>();
        for (CustomerDto customer : dataClient.getAllCustomers()) {
            for (String part : customer.name().toLowerCase().split("\\s+")) {
                if (part.length() >= 3 && words.contains(part)) {
                    matches.add(customer.id());
                    break;
                }
            }
        }
        return matches.size() == 1 ? matches.get(0) : null;
    }
}