package com.example.miniproject;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class SignInForm {

    private final Stage stage = new Stage();

    public SignInForm() {
        stage.setTitle("Sign In");
        stage.setResizable(false);

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));

        Text scenetitle = new Text("Welcome");
        scenetitle.setFont(Font.font("Tahoma", FontWeight.NORMAL, 20));
        grid.add(scenetitle, 0, 0, 2, 1);

        Label userName = new Label("User Name:");
        grid.add(userName, 0, 1);

        TextField userTextField = new TextField();
        grid.add(userTextField, 1, 1);

        Label pw = new Label("Password:");
        grid.add(pw, 0, 2);

        PasswordField pwBox = new PasswordField();
        grid.add(pwBox, 1, 2);

        Button btn = new Button("Sign in");
        grid.add(btn, 1, 4);

        Text errorMsg = new Text();
        errorMsg.setFill(Color.RED);
        grid.add(errorMsg, 0, 5, 2, 1);

        Scene loginScene = new Scene(grid, 320, 260);
        stage.setScene(loginScene);

        btn.setOnAction(evt -> {
            String username = userTextField.getText();
            String password = pwBox.getText();

            if (username.equals("") || password.equals("")) {
                errorMsg.setText("Username and password are required!");
            } else if (!username.equals("admin") || !password.equals("123456")) {
                errorMsg.setText("Incorrect username and/or password");
            } else {
                stage.close();
                new OrderSystem().show();
            }
        });
    }

    public void show() {
        stage.show();
    }
}