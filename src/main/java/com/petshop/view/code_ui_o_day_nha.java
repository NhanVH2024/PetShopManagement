package com.petshop.view;

import static com.petshop.view.BaseView.*;

import com.petshop.controller.*;
import com.petshop.model.Employee;
import java.io.File;
import java.util.*;
import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class code_ui_o_day_nha extends Application {
    private final PetShopController controller = new PetShopControllerImpl();
    private Stage stage;

    public static void main(String[] args) { launch(args); }

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        stage.setTitle("PAWS & CO - Pet Shop Management");
        stage.setScene(new Scene(new LoginView(controller, this::showCoverScreen).build(), 540, 480));
        stage.show();
    }

    private void showCoverScreen(Employee user) {
        Label tag = new Label("✨ WELCOME BACK, " + user.getName().toUpperCase());
        tag.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: " + HONEY + ";");
        Label hero = new Label("Treat Your\nPet\nlike royalty!");
        hero.setStyle("-fx-font-size: 46px; -fx-font-weight: bold; -fx-text-fill: " + BROWN + ";");
        Button shopBtn = new Button("SHOP NOW  →");
        shopBtn.setStyle("-fx-background-color: #F28B5B; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px; -fx-background-radius: 0; -fx-padding: 12 28; -fx-cursor: hand;");
        shopBtn.setOnAction(e -> showMainScreen(user));
        Label sub = new Label("FREE DELIVERY  •  🐶 Dogs   🐱 Cats   🐦 Birds   🦴 Supplies");
        sub.setStyle("-fx-text-fill: #7A6248; -fx-font-weight: bold; -fx-font-size: 13px;");
        VBox left = new VBox(16, tag, hero, shopBtn, sub); left.setAlignment(Pos.CENTER_LEFT);

        StackPane right = new StackPane(); right.setPrefSize(380, 380);
        right.setStyle("-fx-background-color: #EFE2D0; -fx-border-color: #DECBB7;");
        String imgPath = controller.getAvailablePets().stream().map(p -> p.getPhotoPath()).filter(s -> s != null && !s.isBlank()).findFirst().orElse("pet_images/hero_dog.png");
        File f = new File(imgPath.trim().replace("\"", ""));
        var res = f.exists() ? null : getClass().getResource(imgPath.startsWith("/") ? imgPath : "/" + imgPath);
        String uri = f.exists() ? f.toURI().toString() : (res != null ? res.toExternalForm() : null);
        if (uri != null) right.getChildren().add(new ImageView(new Image(uri, 340, 340, true, true)));
        else { Label dogArt = new Label("🐕"); dogArt.setStyle("-fx-font-size: 170px;"); right.getChildren().add(dogArt); }

        HBox center = new HBox(50, left, right); center.setAlignment(Pos.CENTER); center.setPadding(new Insets(30));
        BorderPane root = new BorderPane(center); root.setStyle("-fx-background-color: #F5EBE0;");
        stage.setScene(new Scene(root, 1220, 760)); stage.centerOnScreen();
    }

    private void showMainScreen(Employee user) {
        boolean canManage = user.canDelete();
        List<BaseView> views = new ArrayList<>(List.of(new PosView(controller), new PetsView(controller, canManage),
                new ProductsView(controller, canManage), new CustomersView(controller)));
        if (user.canViewReports()) views.add(new ReportView(controller));

        BorderPane shell = new BorderPane(); shell.setStyle("-fx-background-color: " + BG_CREAM + ";");
        Label badge = new Label("🐾"); badge.setStyle("-fx-background-color: #F3E5D0; -fx-padding: 8 10; -fx-font-size: 16px;");
        Label brand = new Label("Paws & Co"); brand.setStyle("-fx-font-size: 19px; -fx-font-weight: bold; -fx-text-fill: " + BROWN + ";");
        HBox logoBox = new HBox(10, badge, brand); logoBox.setAlignment(Pos.CENTER_LEFT); logoBox.setPadding(new Insets(4, 0, 16, 2));

        VBox nav = new VBox(6, logoBox); ToggleGroup grp = new ToggleGroup();
        String base = "-fx-alignment: CENTER_LEFT; -fx-background-radius: 0; -fx-padding: 11 14; -fx-font-size: 13px; -fx-font-weight: bold; -fx-cursor: hand;";
        for (BaseView v : views) {
            ToggleButton b = new ToggleButton(v.getMenuTitle()); b.setToggleGroup(grp); b.setMaxWidth(Double.MAX_VALUE);
            b.selectedProperty().addListener((o, a, sel) -> b.setStyle(base + (sel ? "-fx-background-color: #F3E5D0; -fx-text-fill: " + BROWN + ";" : "-fx-background-color: transparent; -fx-text-fill: #8C735B;")));
            b.setOnAction(e -> { b.setSelected(true); shell.setCenter(v.build()); v.refresh(); });
            nav.getChildren().add(b);
        }

        Label uName = new Label("👤 " + user.getName()), uRole = new Label(user.getRole());
        uName.setStyle("-fx-font-weight: bold; -fx-text-fill: " + BROWN + ";"); uRole.setStyle("-fx-font-size: 11px; -fx-text-fill: #8C735B;");
        Button logout = new Button("Log out"); logout.setStyle(BTN_HONEY); logout.setMaxWidth(Double.MAX_VALUE); logout.setOnAction(e -> start(stage));
        VBox profile = new VBox(6, uName, uRole, logout); profile.setPadding(new Insets(12));
        profile.setStyle("-fx-background-color: " + BG_CREAM + "; -fx-border-color: #E2D3C1;");

        Region sp = new Region(); VBox.setVgrow(sp, Priority.ALWAYS);
        VBox sidebar = new VBox(10, nav, sp, profile); sidebar.setPrefWidth(220); sidebar.setPadding(new Insets(18));
        sidebar.setStyle("-fx-background-color: white; -fx-border-color: #E2D3C1; -fx-border-width: 0 1 0 0;");
        shell.setLeft(sidebar); ((ToggleButton) nav.getChildren().get(1)).fire();

        StackPane frame = new StackPane(shell); frame.setPadding(new Insets(10)); frame.setStyle("-fx-background-color: #DFCBB2;");
        stage.setScene(new Scene(frame, 1240, 770)); stage.centerOnScreen();
    }
}