package com.petshop.view;

import com.petshop.controller.PetShopController;
import com.petshop.model.Product;
import javafx.collections.*;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class ProductsView extends BaseView {
    private final boolean canManage;
    private final ObservableList<Product> data = FXCollections.observableArrayList();
    private final Label totalLbl = new Label("0"), lowLbl = new Label("0"), unitsLbl = new Label("0");

    public ProductsView(PetShopController controller, boolean canManage) {
        super(controller, "🦴 Products"); this.canManage = canManage;
    }

    @Override
    public Region build() {
        FilteredList<Product> filtered = new FilteredList<>(data, p -> true);
        TableView<Product> table = newTable(filtered, "No product found 🦴"); table.setFixedCellSize(52);
        table.getColumns().addAll(col("ID", 50, Product::getId),
                styledCol("Product", 240, p -> p, (c, p) -> {
                    Label n = new Label(p.getName()); n.setStyle("-fx-font-weight: bold; -fx-text-fill: " + BROWN + ";");
                    Label cat = new Label(p.getCategory()); cat.setStyle("-fx-font-size: 11px; -fx-text-fill: #8C735B;");
                    c.setGraphic(new VBox(2, n, cat));
                }),
                styledCol("Stock Status", 120, Product::getStock, (c, v) -> { c.setAlignment(Pos.CENTER); c.setGraphic(v <= LOW_STOCK ? pill("Low: " + v, "#FCE8E6", "#B83B3B") : pill(v + " in stock", "#E3F5EA", "#237A4B")); }),
                moneyCol("Price", 130, Product::getPrice));

        TextField search = new TextField(); search.setPromptText("🔍 Search product or category..."); search.setPrefWidth(270); search.setStyle(INPUT_STYLE);
        search.textProperty().addListener((o, a, b) -> { String q = b.trim().toLowerCase(); filtered.setPredicate(p -> q.isEmpty() || (p.getName() + " " + p.getCategory()).toLowerCase().contains(q)); });

        Button addBtn = new Button("+ Add Product"), editBtn = new Button("Edit"), delBtn = new Button("Delete"), refBtn = new Button("↻");
        addBtn.setStyle(BTN_HONEY); editBtn.setStyle(BTN_SOFT); delBtn.setStyle(BTN_DANGER); refBtn.setStyle(BTN_SOFT);
        editBtn.disableProperty().bind(table.getSelectionModel().selectedItemProperty().isNull());
        delBtn.disableProperty().bind(table.getSelectionModel().selectedItemProperty().isNull());
        addBtn.setOnAction(e -> InventoryDialogs.productDialog(null).ifPresent(p -> { if (runSafely(() -> controller.addProduct(p))) refresh(); }));
        editBtn.setOnAction(e -> { Product s = table.getSelectionModel().getSelectedItem(); if (s != null) InventoryDialogs.productDialog(s).ifPresent(p -> { if (runSafely(() -> controller.updateProduct(p))) refresh(); }); });
        delBtn.setOnAction(e -> { Product s = table.getSelectionModel().getSelectedItem(); if (s != null && confirm("Delete product", "Delete \"" + s.getName() + "\" permanently?") && runSafely(() -> controller.deleteProduct(s.getId()))) refresh(); });
        refBtn.setOnAction(e -> refresh());

        HBox stats = new HBox(14, statCard("🦴", "Total Items", totalLbl, "#F5E8D5"), statCard("⚠️", "Low Stock (<=5)", lowLbl, "#FCE8E6"), statCard("📦", "Total Units", unitsLbl, "#E3F5EA"));
        Region sp = new Region(); HBox.setHgrow(sp, Priority.ALWAYS);
        HBox bar = new HBox(10, sp); bar.setAlignment(Pos.CENTER_LEFT);
        if (canManage) bar.getChildren().addAll(addBtn, editBtn, delBtn);
        bar.getChildren().add(refBtn);

        VBox box = new VBox(14, pageHeader("Products", "Track food, toys & accessories inventory", search), stats, bar, table);
        VBox.setVgrow(table, Priority.ALWAYS); box.setPadding(new Insets(18));
        return box;
    }

    @Override
    public void refresh() {
        runSafely(() -> {
            data.setAll(controller.getAllProducts());
            lowLbl.setText(String.valueOf(data.stream().filter(p -> p.getStock() <= LOW_STOCK).count()));
            totalLbl.setText(String.valueOf(data.size()));
            unitsLbl.setText(String.valueOf(data.stream().mapToInt(Product::getStock).sum()));
        });
    }
}