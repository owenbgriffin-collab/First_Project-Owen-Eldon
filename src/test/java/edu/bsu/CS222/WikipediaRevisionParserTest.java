package edu.bsu.CS222;
import java.io.IOException;
import java.io.InputStream;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class WikipediaRevisionParserTest {
    
    @Test
    public void parseWikipediaRevision() throws IOException {
        WikipediaRevisionParser parser = new WikipediaRevisionParser();
        InputStream testDataStream = Thread.currentThread().getContextClassLoader().getResourceAsStream("wiki.json");
        String timestamp = parser.parse(testDataStream);
        Assertions.assertEquals("2025-09-22T12:41:49Z", timestamp);
        
    }

}