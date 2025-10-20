/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab7;

import javafx.animation.*;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.LineTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 *
 * @author 6245576
 */
public class Lab7 extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {

        Pane leftPane = new Pane();
        leftPane.setPrefSize(320, 300);

        Circle circle = new Circle();
        circle.setRadius(25);
        circle.setFill(Color.RED);
        circle.setCenterX(100);
        circle.setCenterY(100);

        double startX = 60;
        double startY = 60;
        double width = 200;
        double height = 150;

        Path path = new Path();
        MoveTo m = new MoveTo(startX, startY);
        LineTo l1 = new LineTo(startX + width, startY);
        LineTo l2 = new LineTo(startX + width, startY + height);
        LineTo l3 = new LineTo(startX, startY + height);
        LineTo l4 = new LineTo(startX, startY);

        path.getElements().addAll(m, l1, l2, l3, l4);
        path.setStroke(Color.BLACK);

        leftPane.getChildren().addAll(path, circle);

        Pane rightPane = new Pane();
        rightPane.setPrefSize(320, 300);

        Text text = new Text("Lebron James");
        text.setFont(Font.font(20));
        text.setX(130);
        text.setY(150);
        rightPane.getChildren().add(text);

        Button startBtn = new Button("Start");
        Button resetBtn = new Button("Reset");
        Button exitBtn = new Button("Exit");

        HBox buttonBox = new HBox();
        buttonBox.getChildren().addAll(startBtn, resetBtn, exitBtn);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setSpacing(10);

        HBox topBox = new HBox();
        topBox.getChildren().addAll(leftPane, rightPane);
        topBox.setAlignment(Pos.CENTER);
        topBox.setSpacing(10);

        VBox root = new VBox();
        root.getChildren().addAll(topBox, buttonBox);
        root.setAlignment(Pos.CENTER);
        root.setSpacing(10);

        PathTransition pT = new PathTransition();
        pT.setNode(circle);
        pT.setPath(path);
        pT.setDuration(Duration.seconds(8));
        pT.setCycleCount(Animation.INDEFINITE);
        pT.setAutoReverse(true);

        FadeTransition fade = new FadeTransition();
        fade.setNode(text);
        fade.setDuration(Duration.seconds(2));
        fade.setFromValue(1);
        fade.setToValue(0.3);

        RotateTransition rotate = new RotateTransition();
        rotate.setNode(text);
        rotate.setDuration(Duration.seconds(2));
        rotate.setByAngle(360);

        ScaleTransition scale = new ScaleTransition();
        scale.setNode(text);
        scale.setDuration(Duration.seconds(2));
        scale.setToX(1.5);
        scale.setToY(1.5);

        TranslateTransition translate = new TranslateTransition();
        translate.setNode(text);
        translate.setDuration(Duration.seconds(2));
        translate.setByY(-80);

        SequentialTransition sT = new SequentialTransition();
        sT.getChildren().addAll(fade, scale, rotate, translate);
        sT.setCycleCount(Animation.INDEFINITE);
        sT.setAutoReverse(true);

        Scene scene = new Scene(root, 700, 420);
        stage.setTitle("Lab 7");
        stage.setScene(scene);
        stage.show();

        startBtn.setOnAction(e -> {
            pT.play();
            sT.play();
        });

        resetBtn.setOnAction(e -> {
            pT.stop();
            sT.stop();
            circle.setTranslateX(0);
            circle.setTranslateY(0);
            circle.setRotate(0);
            text.setScaleX(1);
            text.setScaleY(1);
            text.setRotate(0);
            text.setTranslateY(0);
        });

        exitBtn.setOnAction(e -> {
            stage.close();
        });
    }

}
