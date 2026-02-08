import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        TextField t1=new TextField();
        t1.setEditable(false);
        t1.setMinHeight(50);
        Button b0=new Button("0");
        Button b1=new Button("1");
        Button b2=new Button("2");
        Button b3=new Button("3");
        Button b4=new Button("4");
        Button b5=new Button("5");
        Button b6=new Button("6");
        Button b7=new Button("7");
        Button b8=new Button("8");
        Button b9=new Button("9");
        Button b10=new Button("+");
        Button b12=new Button("-");
        Button b13=new Button("*");
        Button b14=new Button("/");
        Button b15=new Button(".");
        Button b16=new Button("=");
        Button b00=new Button("c");
        //action de buttons
        b0.setOnAction(actionEvent -> {
            t1.appendText("0");
        });
        b1.setOnAction(actionEvent -> {
            t1.appendText("1");
        });
        b2.setOnAction(actionEvent -> {
            t1.appendText("2");
        });
        b3.setOnAction(actionEvent -> {
            t1.appendText("3");
        });
        b4.setOnAction(actionEvent -> {
            t1.appendText("4");
        });
        b5.setOnAction(actionEvent -> {
            t1.appendText("5");
        });
        b6.setOnAction(actionEvent -> {
            t1.appendText("6");
        });
        b7.setOnAction(actionEvent -> {
            t1.appendText("7");
        });
        b8.setOnAction(actionEvent -> {
            t1.appendText("8");
        });
        b9.setOnAction(actionEvent -> {
            t1.appendText("9");
        });
        b10.setOnAction(actionEvent -> {
            t1.appendText("+");
        });
        b12.setOnAction(actionEvent -> {
            t1.appendText("-");
        });
        b13.setOnAction(actionEvent -> {
            t1.appendText("*");
        });
        b14.setOnAction(actionEvent -> {
            t1.appendText("/");
        });
        b15.setOnAction(actionEvent -> {
            t1.appendText(".");
        });
        b16.setOnAction(actionEvent -> {
            t1.appendText("=");
        });
        b00.setOnAction(actionEvent -> {
            t1.clear();
        });
        //positionons les buttons dans la scene
        GridPane grid=new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.setAlignment(Pos.CENTER);
        grid.add(b0,0,3);
        grid.add(b1,0,0);
        grid.add(b2,1,0);
        grid.add(b3,2,0);
        grid.add(b4,0,1);
        grid.add(b5,1,1);
        grid.add(b6,2,1);
        grid.add(b7,0,2);
        grid.add(b8,1,2);
        grid.add(b9,2,2);
        grid.add(b10,3,0);
        grid.add(b12,3,1);
        grid.add(b13,3,2);
        grid.add(b14,3,3);
        grid.add(b15,1,3);
        grid.add(b16,2,3);
        //box
        VBox box=new VBox(20,t1,grid);
        VBox box1=new VBox(10);
        box1.getChildren().addAll(b00);
        box1.setAlignment(Pos.CENTER);
        VBox B= new VBox(20,box,box1);
        Scene s1=new Scene(B,300,300);
        primaryStage.setScene(s1);
        primaryStage.setTitle("MyCalculator");
        primaryStage.show();
    }
    public static void main(String[] args) {
        launch(args);
        }
}