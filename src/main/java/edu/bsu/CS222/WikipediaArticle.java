package edu.bsu.CS222;

import net.minidev.json.JSONArray;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Objects;
import java.util.Scanner;

//Some parsing happens
//Redirecting

public class WikipediaArticle {
    JSONArray users = new JSONArray();
    JSONArray time =  new JSONArray();
    JSONArray redirect = new JSONArray();

    WikipediaRevisionReader url = new WikipediaRevisionReader();
    WikipediaRevisionParser parser = new WikipediaRevisionParser();

    protected void createWikipediaInformation() throws IOException, URISyntaxException {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Wikipedia article title:");
        String title = scanner.nextLine();
        if (Objects.equals(title, "")) {
            System.err.println("No page found");
            throw new NullPointerException("Please enter a valid title");
        }
        users = parser.reverseInfo(parser.parseUsers(url.connectToWikipedia(title).getInputStream()));
        time = parser.reverseInfo(parser.parseTime(url.connectToWikipedia(title).getInputStream()));
        redirect = parser.redirect(url.connectToWikipedia(title).getInputStream());

        scanner.close();
    }
    protected void printWikipediaInformation (){
        if (users.isEmpty()){
            System.err.println("No page found");
            throw new IllegalArgumentException("User entered an invalid page title");
        }
        int count = 1;
        for (int i = users.size() - 1; i >= 0; i--) {
            System.out.printf("%d) %s  %s\n", count, time.get(i), users.get(i));
            count += 1;
        }


        if (redirect != null){
            System.out.printf("From: %s  To: %s", redirect.get(0), redirect.get(1));
        }
    }
}
