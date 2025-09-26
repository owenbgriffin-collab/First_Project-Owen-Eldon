package edu.bsu.CS222;
import java.io.IOException;
import java.io.InputStream;
import java.net.*;
import java.nio.charset.Charset;
import java.util.Scanner;

//Grabs the revisions from the wiki article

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
    @Deprecated
    private String getRevisionFromJson(String title) throws IOException {
        String URLString = String.format("https://en.wikipedia.org/w/%s.json", title);
        String encodedURLString = URLEncoder.encode(URLString, Charset.defaultCharset());
        try {
            URL url = new URL(encodedURLString);
            URLConnection connection = url.openConnection();
            connection.setRequestProperty("User-Agent",
                    "FirstProject/0.1 (academic use; https://example.com)");
            InputStream inputStream = connection.getInputStream();
            WikipediaRevisionParser parser = new WikipediaRevisionParser();
            return parser.parse(inputStream);
        } catch (MalformedURLException MalformedURLException) {
            throw new RuntimeException(MalformedURLException);
        }
    }

    public URLConnection connectToWikipedia(String title) {
        try {
            String URL = "https://en.wikipedia.org/w/api.php?action=query&format=json&prop=revisions&titles=" +
                    URLEncoder.encode(title, Charset.defaultCharset()) + "&rvprop=timestamp" + URLEncoder.encode("|", Charset.defaultCharset()) +
                    "user&rvlimit=15&redirects";
            URI uri = new URI(URL);
            URLConnection connection = uri.toURL().openConnection();
            connection.setRequestProperty("User-Agent", "FirstProject/0.1 (eddiejuliancaballer@bsu.edu)");
            connection.connect();
            return connection;
        } catch (UnknownHostException e){

            System.err.println("Connection refused: " + e.getMessage());
            return null;
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}


