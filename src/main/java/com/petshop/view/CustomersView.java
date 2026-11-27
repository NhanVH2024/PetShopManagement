package com.petshop.view;

import com.petshop.controller.PetShopController;
import com.petshop.model.Customer;
import javafx.collections.*;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class CustomersView extends BaseView {
    private final ObservableList<Customer> data = FXCollections.observableArrayList();

    public CustomersView(PetShopController controller) { super(controller, "❤️ Customers"); }

    @Override
    public Region build() {
        FilteredList<Customer> filtered = new FilteredList<>(data, c -> true);
        TableView<Customer> table = newTable(filtered, "No customer found ❤️"); table.setFixedCellSize(50);
        table.getColumns().addAll(col("ID", 50, Customer::getId),
                styledCol("Customer", 180, c -> c.getName(), (cell, n) -> { cell.setText("👤  " + n); cell.setStyle("-fx-font-weight: bold; -fx-text-fill: " + BROWN + ";"); }),
                col("Phone", 130, Customer::getPhone), col("Email", 200, Customer::getEmail), col("Address", 250, Customer::getAddress));

        TextField search = new TextField(); search.setPromptText("🔍 Search name, phone or email..."); search.setPrefWidth(270); search.setStyle(INPUT_STYLE);
        search.textProperty().addListener((o, a, b) -> {
            String q = b.trim().toLowerCase();
            filtered.setPredicate(c -> q.isEmpty() || (c.getName() + " " + (c.getPhone() == null ? "" : c.getPhone()) + " " + (c.getEmail() == null ? "" : c.getEmail())).toLowerCase().contains(q));
        });

        Button addBtn = new Button("+ Add Customer"); addBtn.setStyle(BTN_HONEY);
        addBtn.setOnAction(e -> InventoryDialogs.customerDialog().ifPresent(c -> { if (runSafely(() -> controller.addCustomer(c))) refresh(); }));
        Button refBtn = new Button("↻"); refBtn.setStyle(BTN_SOFT); refBtn.setOnAction(e -> refresh());

        Region sp = new Region(); HBox.setHgrow(sp, Priority.ALWAYS);
        HBox bar = new HBox(10, sp, addBtn, refBtn); bar.setAlignment(Pos.CENTER_LEFT);
        VBox box = new VBox(14, pageHeader("Customers", "Pet parents & loyal store members", search), bar, table);
        VBox.setVgrow(table, Priority.ALWAYS); box.setPadding(new Insets(18));
        return box;
    }

    @Override
    public void refresh() { runSafely(() -> data.setAll(controller.getAllCustomers())); }
}