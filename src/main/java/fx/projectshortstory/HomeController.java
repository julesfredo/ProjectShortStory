package fx.projectshortstory;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

import java.io.IOException;

public class HomeController {
    @FXML
    private TextField title, author, year;
    @FXML
    private TextArea description;

    private Stage stage;
    private Scene scene;
    private Parent root;

    @FXML
    public void postStory (ActionEvent event) {
    //        API Call
    String titleStr = title.getText();
    String authorStr = author.getText();
    String yearInt = year.getText();
    String desc = description.getText();

//        POST(titleStr, authorStr, yearInt, desc)
System.out.println("Story Posted");
}
    public void switchToScene2(ActionEvent event) throws IOException {

        root = FXMLLoader.load(getClass().getResource("test.fxml"));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
