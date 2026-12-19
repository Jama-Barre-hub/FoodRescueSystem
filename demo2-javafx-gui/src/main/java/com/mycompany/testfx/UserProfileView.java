package com.mycompany.testfx;

/*
 * Project: Food Rescue System (BICS 1304 Practical Demo 2, Group 5)
 * Author: Jama Barre Adan
 * Matric Number: 2516191
 */

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * JavaFX screen for the User class: register a new user, select a user
 * from the table, update the name and email, and clear the form.
 * The GUI only works with User through its constructor, getters and setters.
 */
public class UserProfileView extends Application {

    // Logic side: the list of User objects shown in the table
    private final ObservableList<User> users = FXCollections.observableArrayList();

    // Form fields
    private final TextField idField = new TextField();
    private final TextField nameField = new TextField();
    private final TextField emailField = new TextField();

    // Buttons
    private final Button registerButton = new Button("Register");
    private final Button updateButton = new Button("Update");
    private final Button clearButton = new Button("Clear");

    // Table and messages
    private final TableView<User> userTable = new TableView<>(users);
    private final Label statusLabel = new Label("Fill in the form to register a user.");
    private final Label countLabel = new Label();

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        root.setTop(buildHeader());
        root.setLeft(buildForm());
        root.setCenter(buildTablePanel());
        root.setStyle("-fx-background-color: #f4f7f5;");

        updateCount();
        showUpdateMode(false);

        Scene scene = new Scene(root, 920, 500);
        stage.setTitle("Food Rescue System - User Registration");
        stage.setScene(scene);
        stage.show();
    }

    // Green title bar at the top of the window
    private VBox buildHeader() {
        Label title = new Label("Food Rescue System");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: white;");
        Label subtitle = new Label("User Registration and Profile");
        subtitle.setStyle("-fx-font-size: 14px; -fx-text-fill: #d8efe4;");

        VBox header = new VBox(2, title, subtitle);
        header.setPadding(new Insets(14, 20, 14, 20));
        header.setStyle("-fx-background-color: #1f7a54;");
        return header;
    }

    // Left side: input form, buttons and status message
    private VBox buildForm() {
        idField.setId("idField");
        nameField.setId("nameField");
        emailField.setId("emailField");
        registerButton.setId("registerButton");
        updateButton.setId("updateButton");
        clearButton.setId("clearButton");
        statusLabel.setId("statusLabel");

        idField.setPromptText("e.g. U001");
        nameField.setPromptText("e.g. Ali Hassan");
        emailField.setPromptText("e.g. ali@example.com");
        idField.setTooltip(new Tooltip("The User ID cannot be changed after registration."));
        idField.setPrefWidth(240);
        nameField.setPrefWidth(240);
        emailField.setPrefWidth(240);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);
        grid.add(new Label("User ID:"), 0, 0);
        grid.add(idField, 1, 0);
        grid.add(new Label("Name:"), 0, 1);
        grid.add(nameField, 1, 1);
        grid.add(new Label("Email:"), 0, 2);
        grid.add(emailField, 1, 2);

        // Event handling: each button calls one method
        registerButton.setOnAction(e -> handleRegister());
        updateButton.setOnAction(e -> handleUpdate());
        clearButton.setOnAction(e -> clearForm());
        registerButton.setDefaultButton(true);   // Enter key registers

        styleButton(registerButton, "#1f7a54");
        styleButton(updateButton, "#2f6fa3");
        styleButton(clearButton, "#6b7280");

        HBox buttons = new HBox(10, registerButton, updateButton, clearButton);

        statusLabel.setWrapText(true);
        statusLabel.setMaxWidth(340);

        Label formTitle = new Label("User Details");
        formTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        VBox form = new VBox(16, formTitle, grid, buttons, statusLabel);
        form.setPadding(new Insets(20));
        form.setPrefWidth(400);
        form.setStyle("-fx-background-color: white; -fx-border-color: #dfe6e2;");
        return form;
    }

    // Right side: table of registered users
    private VBox buildTablePanel() {
        userTable.setId("userTable");

        TableColumn<User, String> idCol = new TableColumn<>("User ID");
        idCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getUserId()));
        idCol.setPrefWidth(80);

        TableColumn<User, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getName()));
        nameCol.setPrefWidth(150);

        TableColumn<User, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getEmail()));
        emailCol.setPrefWidth(246);

        userTable.getColumns().add(idCol);
        userTable.getColumns().add(nameCol);
        userTable.getColumns().add(emailCol);
        userTable.setPlaceholder(new Label("No users registered yet."));

        // Selecting a row loads that user into the form for updating
        userTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldUser, selected) -> {
                    if (selected != null) {
                        loadUser(selected);
                    }
                });

        Label tableTitle = new Label("Registered Users (click a row to edit)");
        tableTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        countLabel.setId("countLabel");

        VBox panel = new VBox(10, tableTitle, userTable, countLabel);
        panel.setPadding(new Insets(20));
        VBox.setVgrow(userTable, Priority.ALWAYS);
        panel.setAlignment(Pos.TOP_LEFT);
        return panel;
    }

    // Register: read the form, check it, then create a new User object
    private void handleRegister() {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();

        if (id.isEmpty() || name.isEmpty() || email.isEmpty()) {
            showError("Please fill in User ID, Name and Email.");
            return;
        }
        if (findUser(id) != null) {
            showError("User ID " + id + " is already registered.");
            return;
        }
        if (!isValidEmail(email)) {
            showError("Please enter a valid email address.");
            return;
        }

        User user = new User(id, name, email);   // uses the User constructor
        users.add(user);
        updateCount();
        clearForm();
        showSuccess("User " + user.getUserId() + " (" + user.getName() + ") registered.");
    }

    // Update: change name and email of the selected User with its setters
    private void handleUpdate() {
        User selected = userTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Select a user in the table first.");
            return;
        }

        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        if (name.isEmpty() || email.isEmpty()) {
            showError("Name and Email cannot be empty.");
            return;
        }
        if (!isValidEmail(email)) {
            showError("Please enter a valid email address.");
            return;
        }

        selected.setName(name);     // setter from User
        selected.setEmail(email);   // setter from User
        userTable.refresh();
        showSuccess("User " + selected.getUserId() + " updated. The User ID stays the same.");
    }

    // Put the selected user's values into the form; the ID is read-only
    private void loadUser(User user) {
        idField.setText(user.getUserId());
        nameField.setText(user.getName());
        emailField.setText(user.getEmail());
        showUpdateMode(true);
        showInfo("Editing " + user.getUserId() + ". Change Name or Email, then click Update.");
    }

    // Empty the form and go back to register mode
    private void clearForm() {
        idField.clear();
        nameField.clear();
        emailField.clear();
        userTable.getSelectionModel().clearSelection();
        showUpdateMode(false);
        showInfo("Fill in the form to register a user.");
    }

    // Register mode: ID can be typed. Update mode: ID is locked (no setter in User)
    private void showUpdateMode(boolean editing) {
        idField.setDisable(editing);
        registerButton.setDisable(editing);
        updateButton.setDisable(!editing);
    }

    private User findUser(String id) {
        for (User u : users) {
            if (u.getUserId().equalsIgnoreCase(id)) {
                return u;
            }
        }
        return null;
    }

    // Simple check: text before and after "@", and a dot in the domain
    private boolean isValidEmail(String email) {
        int at = email.indexOf('@');
        return at > 0 && email.indexOf('.', at) > at + 1 && !email.endsWith(".");
    }

    private void updateCount() {
        countLabel.setText("Total registered users: " + users.size());
    }

    private void showSuccess(String message) {
        statusLabel.setText(message);
        statusLabel.setStyle("-fx-text-fill: #1f7a54; -fx-font-weight: bold;");
    }

    private void showError(String message) {
        statusLabel.setText(message);
        statusLabel.setStyle("-fx-text-fill: #b42318; -fx-font-weight: bold;");
    }

    private void showInfo(String message) {
        statusLabel.setText(message);
        statusLabel.setStyle("-fx-text-fill: #374151;");
    }

    private void styleButton(Button button, String color) {
        button.setStyle("-fx-background-color: " + color + "; -fx-text-fill: white; "
                + "-fx-font-weight: bold; -fx-background-radius: 4;");
        button.setPrefWidth(100);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
