package com.rohanjawale.jobwatcher;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class RequirementExtractorTest {

    @Test
    void findsMinimumGpa() {
        RequirementExtractor extractor = new RequirementExtractor();

        Double gpa = extractor.extractMinGpa("Minimum 3.0 GPA required");

        assertEquals(3.0, gpa);
    }

    @Test
    void findsDifferentGpa(){
        RequirementExtractor extractor = new RequirementExtractor();
        Double gpa = extractor.extractMinGpa("Minimum 3.5 GPA required");

        assertEquals(3.5, gpa);
    }


}