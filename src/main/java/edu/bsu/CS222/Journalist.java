package edu.bsu.CS222;

import java.net.MalformedURLException;
import java.net.UnknownHostException;
import java.rmi.NoSuchObjectException;
import java.util.Scanner;

public class Journalist {
    //Main method that asks for user input
    //Also prints output
    // Asks for title
    public static void main(String[] args){
        try {
            WikipediaArticle article = new WikipediaArticle();
            article.createWikipediaInformation();
            article.printWikipediaInformation();
        } catch (Exception e){
            System.err.println("Process failed try again");
        }
    }

    protected String getArticleTitle(WikipediaArticle article){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter the article title");
        return scanner.nextLine();
    }
    protected String getArticleInfo(String articleInfo){
        System.out.println(articleInfo);
        return articleInfo;
    }
    protected void printWikipediaProgramEnd(){
        System.out.println("Wikipedia program end");
    }

    public static class WikiErrors {
        protected String errorMessage(String articleName, Exception exception) {
            if (articleName.isEmpty()) {
                return "Article doesn't exist";
            } else if (exception instanceof MalformedURLException) {
                return "Article URL is invalid";
            } else if (exception instanceof UnknownHostException) {
                return "Article host is invalid";
            } else if (exception instanceof NoSuchObjectException) {
                return "Article doesn't exist";
            }else {
                return "Unknown Error";
            }
        }
    }
}
