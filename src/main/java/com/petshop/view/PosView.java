package com.petshop.view;

import com.petshop.controller.PetShopController;
import com.petshop.model.*;
import javafx.collections.*;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class PosView extends BaseView {
    private final ObservableList<Pet> pets = FXCollections.observableArrayList();
    private final ObservableList<Product> products = FXCollections.observableArrayList();
    private final ObservableList<Customer> customers = FXCollections.observableArrayList();
    private final ObservableList<OrderLine> cart = FXCollections.observableArrayList();
    private final TableView<Pet> petTable = new TableView<>(pets);
    private final TableView<Product> prodTable = new TableView<>(products);
    private final Spinner<Integer> qtySpinner = new Spinner<>(1, 999, 1);
    private final ComboBox<Customer> customerBox = new ComboBox<>(customers);

    public PosView(PetShopController controller) { super(controller, "🛒 New Order"); }

    @Override
    public Region build() {
        petTable.setFixedCellSize(56);
        petTable.getColumns().addAll(photoCol("Photo", 64, Pet::getPhotoPath), col("Name", 120, Pet::getName), col("Species", 80, Pet::getSpecies), col("Breed", 120, Pet::getBreed), moneyCol("Price", 110, Pet::getPrice));
        petTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        Button addPet = new Button("🐾 Add Pet to Cart"); addPet.setStyle(BTN_HONEY);
        addPet.disableProperty().bind(petTable.getSelectionModel().selectedItemProperty().isNull());
        addPet.setOnAction(e -> addPet());
        VBox petBox = new VBox(10, petTable, addPet); VBox.setVgrow(petTable, Priority.ALWAYS); petBox.setPadding(new Insets(10));

        prodTable.setFixedCellSize(46);
        prodTable.getColumns().addAll(col("ID", 45, Product::getId), col("Name", 180, Product::getName), col("Category", 90, Product::getCategory),
                styledCol("Stock", 85, Product::getStock, (c, v) -> c.setGraphic(v <= LOW_STOCK ? pill(v + " left", "#FCE8E6", "#B83B3B") : pill(v + " in stock", "#E3F5EA", "#237A4B"))),
                moneyCol("Price", 110, Product::getPrice));
        prodTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        qtySpinner.setEditable(true); qtySpinner.setPrefWidth(80);
        Button addProd = new Button("🛍️ Add Product to Cart"); addProd.setStyle(BTN_HONEY);
        addProd.disableProperty().bind(prodTable.getSelectionModel().selectedItemProperty().isNull());
        addProd.setOnAction(e -> addProduct());
        VBox prodBox = new VBox(10, prodTable, new HBox(8, new Label("Qty:"), qtySpinner, addProd)); VBox.setVgrow(prodTable, Priority.ALWAYS); prodBox.setPadding(new Insets(10));

        TabPane catalog = new TabPane(new Tab("🐶 Available Pets", petBox), new Tab("🦴 Pet Supplies", prodBox));
        catalog.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE); catalog.setStyle(CARD);

        BorderPane body = new BorderPane(catalog);
        body.setRight(new PosCartPane(controller, customerBox, cart, this::refresh).build());
        VBox page = new VBox(14, pageHeader("New Order", "Create a cheerful checkout experience", null), body);
        VBox.setVgrow(body, Priority.ALWAYS); page.setPadding(new Insets(18));
        return page;
    }

    private void addPet() {
        Pet p = petTable.getSelectionModel().getSelectedItem(); if (p == null) return;
        if (!p.canSell(1)) { alert(Alert.AlertType.WARNING, "Warning", p.cannotSellMessage()); return; }
        if (cart.stream().anyMatch(l -> l.getItemType() == ItemType.PET && l.getItemId() == p.getId())) { alert(Alert.AlertType.WARNING, "Warning", "This pet is already in the cart."); return; }
        cart.add(new OrderLine(0, 0, ItemType.PET, p.getId(), p.getName(), 1, p.getPrice()));
    }

    private void addProduct() {
        Product p = prodTable.getSelectionModel().getSelectedItem(); if (p == null) return;
        try { qtySpinner.increment(0); } catch (Exception ignored) {}
        int qty = qtySpinner.getValue() == null ? 1 : qtySpinner.getValue();
        int already = cart.stream().filter(l -> l.getItemType() == ItemType.PRODUCT && l.getItemId() == p.getId()).mapToInt(OrderLine::getQuantity).sum();
        if (!p.canSell(already + qty)) { alert(Alert.AlertType.WARNING, "Warning", p.cannotSellMessage()); return; }
        cart.removeIf(l -> l.getItemType() == ItemType.PRODUCT && l.getItemId() == p.getId());
        cart.add(new OrderLine(0, 0, ItemType.PRODUCT, p.getId(), p.getName(), already + qty, p.getPrice()));
    }

    @Override
    public void refresh() {
        runSafely(() -> {
            Customer sel = customerBox.getValue();
            pets.setAll(controller.getAvailablePets()); products.setAll(controller.getAllProducts()); customers.setAll(controller.getAllCustomers());
            if (sel != null) customers.stream().filter(c -> c.getId() == sel.getId()).findFirst().ifPresent(customerBox::setValue);
        });
    }
}