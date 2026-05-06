package com.example.miniproject;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.time.LocalDate;

public class OrderSystem {

    private final Stage stage = new Stage();

    public OrderSystem() {
        stage.setTitle("Order Management System");
        stage.setResizable(false);

        ObservableList<Order> data = FXCollections.observableArrayList();

        TableView<Order> table = new TableView<>();

        TableColumn<Order, String> idCol = new TableColumn<>("Order ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("orderId"));
        idCol.setMinWidth(90);

        TableColumn<Order, String> custCol = new TableColumn<>("Customer");
        custCol.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        custCol.setMinWidth(100);

        TableColumn<Order, String> dateCol = new TableColumn<>("Order Date");
        dateCol.setCellValueFactory(new PropertyValueFactory<>("orderDate"));
        dateCol.setMinWidth(100);

        TableColumn<Order, String> catCol = new TableColumn<>("Category");
        catCol.setCellValueFactory(new PropertyValueFactory<>("category"));
        catCol.setMinWidth(90);

        TableColumn<Order, String> delCol = new TableColumn<>("Delivery");
        delCol.setCellValueFactory(new PropertyValueFactory<>("deliveryType"));
        delCol.setMinWidth(90);

        TableColumn<Order, String> amountCol = new TableColumn<>("Total");
        amountCol.setCellValueFactory(new PropertyValueFactory<>("totalAmount"));
        amountCol.setMinWidth(80);

        TableColumn<Order, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        statusCol.setMinWidth(90);

        table.getColumns().addAll(idCol, custCol, dateCol, catCol, delCol, amountCol, statusCol);
        table.setItems(data);

        GridPane formGrid = new GridPane();
        formGrid.setHgap(10);
        formGrid.setVgap(10);

        Text title = new Text("Order Form");
        title.setFont(Font.font("Tahoma", FontWeight.NORMAL, 28));
        formGrid.add(title, 0, 0, 2, 1);

        Label idLbl = new Label("Order ID:");
        formGrid.add(idLbl, 0, 1);

        TextField idFld = new TextField();
        idFld.setPromptText("Enter Order ID");
        formGrid.add(idFld, 1, 1);

        Label custLbl = new Label("Customer Name:");
        formGrid.add(custLbl, 0, 2);

        TextField custFld = new TextField();
        custFld.setPromptText("Enter Customer Name");
        formGrid.add(custFld, 1, 2);

        Label dateLbl = new Label("Order Date:");
        formGrid.add(dateLbl, 0, 3);

        DatePicker datePck = new DatePicker();
        datePck.setValue(LocalDate.now());
        formGrid.add(datePck, 1, 3);

        Label catLbl = new Label("Category:");
        formGrid.add(catLbl, 0, 4);

        ChoiceBox<String> catChoice = new ChoiceBox<>();
        catChoice.getItems().add("Food");
        catChoice.getItems().add("Electronics");
        catChoice.getItems().add("Clothing");
        catChoice.getItems().add("Other");
        catChoice.getSelectionModel().selectFirst();
        formGrid.add(catChoice, 1, 4);

        Label deliveryLbl = new Label("Delivery Type:");
        formGrid.add(deliveryLbl, 0, 5);

        RadioButton rb1 = new RadioButton("Pickup");
        rb1.setSelected(true);
        RadioButton rb2 = new RadioButton("Delivery");
        ToggleGroup deliveryGroup = new ToggleGroup();
        rb1.setToggleGroup(deliveryGroup);
        rb2.setToggleGroup(deliveryGroup);
        HBox deliveryBox = new HBox(rb1, rb2);
        deliveryBox.setSpacing(25);
        formGrid.add(deliveryBox, 1, 5);

        Label amountLbl = new Label("Total Amount:");
        formGrid.add(amountLbl, 0, 6);

        TextField amountFld = new TextField();
        amountFld.setPromptText("Enter Total Amount");
        formGrid.add(amountFld, 1, 6);

        Label statusLbl = new Label("Status:");
        formGrid.add(statusLbl, 0, 7);

        ChoiceBox<String> statusChoice = new ChoiceBox<>();
        statusChoice.getItems().add("Pending");
        statusChoice.getItems().add("Paid");
        statusChoice.getItems().add("Cancelled");
        statusChoice.getSelectionModel().selectFirst();
        formGrid.add(statusChoice, 1, 7);

        Button submitBtn = new Button("Submit");
        Button goTableBtn = new Button("Go To Table");
        Text msg = new Text();
        msg.setFill(Color.RED);

        HBox buttons = new HBox(10, submitBtn, goTableBtn, msg);
        buttons.setAlignment(Pos.CENTER);

        VBox formRoot = new VBox(20);
        formRoot.setPadding(new Insets(25));
        formRoot.getChildren().addAll(formGrid, buttons);

        Button backBtn = new Button("Back To Form");
        VBox tableRoot = new VBox(20);
        tableRoot.setPadding(new Insets(25));
        tableRoot.getChildren().addAll(backBtn, table);

        Scene formScene = new Scene(formRoot, 720, 560);
        Scene tableScene = new Scene(tableRoot, 720, 560);

        stage.setScene(formScene);

        submitBtn.setOnAction(evt -> {
            String orderId = idFld.getText();
            String customer = custFld.getText();
            String orderDate = datePck.getValue().toString();
            String category = catChoice.getValue();
            String deliveryType = ((RadioButton) deliveryGroup.getSelectedToggle()).getText();
            String totalAmount = amountFld.getText();
            String status = statusChoice.getValue();

            if (!orderId.isEmpty()
                    && !customer.isEmpty()
                    && !orderDate.isEmpty()
                    && !category.isEmpty()
                    && !deliveryType.isEmpty()
                    && !totalAmount.isEmpty()
                    && !status.isEmpty()) {

                data.add(new Order(orderId, customer, orderDate, category, deliveryType, totalAmount, status));

                idFld.setText("");
                custFld.setText("");
                datePck.setValue(LocalDate.now());
                catChoice.getSelectionModel().selectFirst();
                rb1.setSelected(true);
                amountFld.setText("");
                statusChoice.getSelectionModel().selectFirst();
                msg.setText("");
            } else {
                msg.setText("All fields are required!");
            }
        });

        goTableBtn.setOnAction(evt -> stage.setScene(tableScene));
        backBtn.setOnAction(evt -> stage.setScene(formScene));
    }

    public void show() {
        stage.show();
    }
}
