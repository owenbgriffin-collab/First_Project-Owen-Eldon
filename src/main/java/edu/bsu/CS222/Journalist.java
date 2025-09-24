package edu.bsu.CS222;


public class Journalist {

    //Main method creates necessary classes to print information about revisions inside printed terminal.
    //Will ask for a name of an article then will process the request.
    public static void main(String[] args){
        try {
            WikipediaArticle article = new WikipediaArticle();
            article.createWikipediaInformation();
            article.printWikipediaInformation();
        } catch (Exception e){
            System.err.println("Process failed try again");
        }
    }
}
