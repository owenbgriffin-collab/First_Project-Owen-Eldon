package edu.bsu.CS222;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;

public class DisplayFX extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        VBox parent = new VBox();
        parent.getChildren().add(new Label("Wiki Article Search"));

        HBox urlArea = new HBox(new Label("Article Name: "));
        TextField textfield = new TextField();
        urlArea.getChildren().add(textfield);
        parent.getChildren().add(urlArea);

        Button button = new Button("Search Article");
        button.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                WikipediaArticle article = new WikipediaArticle();

                article.printWikipediaInformation();
            }
        });

        Scene scene = new Scene(new Label("Wiki Article Search"));
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
