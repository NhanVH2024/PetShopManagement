package com.petshop.view;

import com.petshop.controller.*;
import com.petshop.model.Employee;
import java.util.function.Consumer;
import javafx.application.Platform;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class LoginView extends BaseView {
    private final Consumer<Employee> onSuccess;

    public LoginView(PetShopController controller, Consumer<Employee> onSuccess) {
        super(controller, "Login");
        this.onSuccess = onSuccess;
    }

    @Override
    public Region build() {
        Label brand = new Label("🐾 PAWS & CO");
        brand.setStyle("-fx-font-size: 13px; -fx-font-weight: bold; -fx-text-fill: " + HONEY + "; -fx-background-color: #FAF4EB; -fx-padding: 4 12;");
        Label title = new Label("Happy Pets,\nHappy Homes");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: " + BROWN + "; -fx-text-alignment: center;");
        Label subtitle = new Label("Sign in to manage your pet store with care");
        subtitle.setStyle("-fx-text-fill: #7A6248;");

        TextField username = new TextField(); username.setPromptText("Username"); username.setStyle(INPUT_STYLE);
        PasswordField password = new PasswordField(); password.setPromptText("Password"); password.setStyle(INPUT_STYLE);
        Label error = new Label(); error.setWrapText(true); error.setStyle("-fx-text-fill: " + DANGER + ";");

        Button loginBtn = new Button("Sign in to Store →");
        loginBtn.setStyle(BTN_HONEY + "-fx-font-size: 14px;");
        loginBtn.setMaxWidth(Double.MAX_VALUE); loginBtn.setDefaultButton(true);
        loginBtn.setOnAction(e -> {
            String u = username.getText().trim(), p = password.getText();
            if (u.isEmpty() || p.isEmpty()) { error.setText("Please enter both username and password."); return; }
            try { onSuccess.accept(controller.login(u, p)); }
            catch (PetShopException ex) { error.setText(ex.getMessage()); password.clear(); }
            catch (Exception ex) { error.setText("System error: cannot reach the database."); }
        });

        VBox card = new VBox(12, brand, title, subtitle, username, password, error, loginBtn);
        card.setAlignment(Pos.CENTER); card.setPadding(new Insets(28));
        card.setMaxWidth(400); card.setMaxHeight(Region.USE_PREF_SIZE);
        card.setStyle(CARD + "-fx-effect: dropshadow(gaussian, rgba(93,58,26,0.12), 14, 0, 0, 4);");

        StackPane root = new StackPane(card); root.setStyle("-fx-background-color: " + BG_CREAM + ";");
        Platform.runLater(username::requestFocus);
        return root;
    }

    @Override
    public void refresh() {}
}