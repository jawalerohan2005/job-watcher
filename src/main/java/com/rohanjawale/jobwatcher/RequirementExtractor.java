package com.rohanjawale.jobwatcher;

import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class RequirementExtractor {
    public Double extractMinGpa(String text){
        Matcher matcher = Pattern.compile("\\d\\.\\d").matcher(text);
        if (matcher.find()) {
            return Double.parseDouble(matcher.group());
        }
        return null;
    }
}
