package com.rohanjawale.jobwatcher;

import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class RequirementExtractor {
    private static final Pattern GPA_PATTERN =
            Pattern.compile("(?i)(\\d\\.\\d+)\\s*GPA|GPA\\D{0,15}(\\d\\.\\d+)");

    public Double extractMinGpa(String text) {
        Matcher matcher = GPA_PATTERN.matcher(text);
        if (matcher.find()) {
            String number = matcher.group(1) != null ? matcher.group(1) : matcher.group(2);
            return Double.parseDouble(number);
        }
        return null;
    }
}
