package fx.projectshortstory;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Slider;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class TestController implements Initializable {
    private Stage stage;
    private Scene scene;
    private Parent root;

    public String ans1, ans2, ans3, ans4, ans5;
    String Low4 = "30";
    String Mid4 = "60";
    String High4 = "90";

    String Low5 = "31";
    String Mid5 = "61";
    String High5 = "91";

    public void switchToScene3(ActionEvent event) throws IOException {
        root = FXMLLoader.load(getClass().getResource("result.fxml"));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    private RadioButton a1, a2, a3, d1, d2, d3;
    @FXML
    private Slider slider1, slider2;

    @FXML
    public void getResults (ActionEvent event) {
        if(a1.isSelected()) {
            setAns1("ATheme1");
        } else if(d1.isSelected()){
            setAns1("DTheme1");
        } else if(a2.isSelected()){
            setAns2("ATheme2");
        } else if(d2.isSelected()){
            setAns2("DTheme2");
        } else if(a3.isSelected()){
            setAns3("ATheme3");
        } else if(d3.isSelected()){
            setAns3("DTheme3");
        }
    }

    @FXML
    public void send4() {
        System.out.println("slider1.getValue()");
        System.out.println(slider1.getValue());
    }
    @FXML
    public void initialize(URL url, ResourceBundle resourceBundle) {
        slider1.valueProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> observableValue, Number number, Number t1) {
                setAns4((int) slider1.getValue());
            }

        });
        slider2.valueProperty().addListener(new ChangeListener<Number>() {
            @Override
            public void changed(ObservableValue<? extends Number> observableValue, Number number, Number t1) {
                setAns5((int) slider2.getValue());
            }
        });
    }

    public String getAns1() {
        return ans1;
    }

    public void setAns1(String ans1) {
        this.ans1 = ans1;
    }

    public String getAns2() {
        return ans2;
    }

    public void setAns2(String ans2) {
        this.ans2 = ans2;
    }

    public String getAns3() {
        return ans3;
    }

    public void setAns3(String ans3) {
        this.ans3 = ans3;
    }

    public String getAns4() {
        return ans4;
    }

    public void setAns4(int val) {
        if(val<34) {
            Low4 = ans4;
            System.out.println("Low1");
        } else if(val< 67) {
            Mid4 = ans4;
            System.out.println("2");
        } else if (val>67) {
            High4 = ans4;
            System.out.println("3");
        }
    }

    public String getAns5() {
        return ans5;
    }

    public void setAns5(double val) {
        if(val<34) {
            Low5 = ans5;
            System.out.println("4");
        } else if(val< 67) {
            Mid5 = ans5;
            System.out.println("5");
        } else if (val>67) {
            High5 = ans5;
            System.out.println("6");
        };
    }
}