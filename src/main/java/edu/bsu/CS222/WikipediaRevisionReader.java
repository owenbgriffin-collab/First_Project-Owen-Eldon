package edu.bsu.CS222;

import java.io.IOException;
import java.io.InputStream;
import java.net.*;
import java.nio.charset.Charset;
import java.util.Scanner;

public class WikipediaRevisionReader {

    public static void main(String[] args) {
        WikipediaRevisionReader revisionReader = new WikipediaRevisionReader();
        Scanner scanner = new Scanner(System.in);
        String line = scanner.nextLine();
        try{
            String timestamp = revisionReader.getRevisionFromJson(line);
            System.out.println(timestamp);
        }catch (IOException ioException) {
            System.err.println("Network connection error: " + ioException.getMessage());
        }
    }

    private String getRevisionFromJson(String title) throws IOException {
        String URLString = String.format("https://en.wikipedia.org/w/%s.json", title);
        String encodedURLString = URLEncoder.encode(URLString, Charset.defaultCharset());
        try {
            URL url = new URL(encodedURLString);
            URLConnection connection = url.openConnection();
            connection.setRequestProperty("User-Agent",
                    "FirstProject/0.1 (academic use; https://en.wikipedia.org/wiki/LeBron_James)");
            InputStream inputStream = connection.getInputStream();
            WikipediaRevisionParser parser = new WikipediaRevisionParser();
            String timestamp = parser.parse(inputStream);
            return timestamp;
        } catch (MalformedURLException MalformedURLException) {
            throw new RuntimeException(MalformedURLException);
        }
    }
}

