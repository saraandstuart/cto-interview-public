package com.citi.cto.ctointerviewpublic;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class JiraIdExtractorTest {

    @Test
    public void extractJiraId() {
        extractJiraIdFromComment("ROD-123: I firstly did such and such", "ROD-123");
        extractJiraIdFromComment("ROD-456 : And then I did such and such", "ROD-456");
        extractJiraIdFromComment(" ROD-789  :  And then I did such and such", "ROD-789");
        extractJiraIdFromComment(" ABC - 789  :  And then I did such and such", "ABC - 789");
    }

    private void extractJiraIdFromComment(String input, String expected) {
        var actual = input.substring(0, input.indexOf(":")).trim();
        Assertions.assertEquals(expected, actual);
    }
}
