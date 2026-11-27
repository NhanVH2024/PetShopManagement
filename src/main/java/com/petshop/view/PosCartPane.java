package com.petshop.view;

import com.petshop.controller.PetShopController;
import com.petshop.model.*;
import java.util.ArrayList;
import javafx.collections.*;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.util.StringConverter;

public class PosCartPane extends BaseView {
    private final ComboBox<Customer> customerBox;
    private final ObservableList<OrderLine> cart;
    private final Runnable onOrderDone;
    private final Label totalLabel = new Label();

    public PosCartPane(PetShopController controller, ComboBox<Customer> customerBox, ObservableList<OrderLine> cart, Runnable onOrderDone) {
        super(controller, "Cart"); this.customerBox = customerBox; this.cart = cart; this.onOrderDone = onOrderDone;
    }

    @Override
    public Region build() {
        customerBox.setPromptText("Select customer"); customerBox.setMaxWidth(Double.MAX_VALUE);
        customerBox.setConverter(new StringConverter<>() {
            @Override public String toString(Customer c) { return c == null ? "" : c.getName() + " - " + c.getPhone(); }
            @Override public Customer fromString(String s) { return null; }
        });
        HBox.setHgrow(customerBox, Priority.ALWAYS);
        Button newCust = new Button("+ New"); newCust.setStyle(BTN_SOFT);
        newCust.setOnAction(e -> InventoryDialogs.customerDialog().ifPresent(c -> {
            if (runSafely(() -> controller.addCustomer(c))) { onOrderDone.run(); customerBox.getSelectionModel().selectLast(); }
        }));

        TableView<OrderLine> cartTable = new TableView<>(cart);
        cartTable.getColumns().addAll(col("Item", 145, OrderLine::getItemName), col("Type", 65, l -> l.getItemType().name()), col("Qty", 45, OrderLine::getQuantity), moneyCol("Subtotal", 110, OrderLine::subtotal));
        cartTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);

        Button removeBtn = new Button("Remove"), clearBtn = new Button("Clear"), checkoutBtn = new Button("✨ Complete Checkout");
        removeBtn.setStyle(BTN_SOFT); clearBtn.setStyle(BTN_SOFT);
        removeBtn.disableProperty().bind(cartTable.getSelectionModel().selectedItemProperty().isNull());
        removeBtn.setOnAction(e -> cart.remove(cartTable.getSelectionModel().getSelectedItem()));
        clearBtn.setOnAction(e -> cart.clear());
        checkoutBtn.setStyle(BTN_HONEY + "-fx-font-size: 15px;"); checkoutBtn.setMaxWidth(Double.MAX_VALUE); checkoutBtn.setOnAction(e -> checkout());

        totalLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: " + BROWN + ";");
        cart.addListener((ListChangeListener<OrderLine>) c -> totalLabel.setText("Total: " + money(cart.stream().mapToLong(OrderLine::subtotal).sum())));
        totalLabel.setText("Total: " + money(0));

        Label sec1 = new Label("👤 Customer"); sec1.setStyle("-fx-font-weight: bold; -fx-text-fill: " + BROWN + ";");
        Label sec2 = new Label("🧾 Order Summary"); sec2.setStyle("-fx-font-weight: bold; -fx-text-fill: " + BROWN + ";");
        VBox right = new VBox(8, sec1, new HBox(8, customerBox, newCust), sec2, cartTable, new HBox(8, removeBtn, clearBtn), totalLabel, checkoutBtn);
        VBox.setVgrow(cartTable, Priority.ALWAYS); right.setPadding(new Insets(12)); right.setPrefWidth(450);
        right.setStyle(CARD); BorderPane.setMargin(right, new Insets(0, 0, 0, 12));
        return right;
    }

    private void checkout() {
        Customer c = customerBox.getValue();
        if (c == null || cart.isEmpty()) { alert(Alert.AlertType.WARNING, "Warning", "Select a customer and add items first."); return; }
        long total = cart.stream().mapToLong(OrderLine::subtotal).sum();
        if (confirm("Confirm order", "Create order for " + c.getName() + "?\nTotal: " + money(total))
                && runSafely(() -> controller.createOrder(c.getId(), new ArrayList<>(cart)))) {
            alert(Alert.AlertType.INFORMATION, "Success", "Order created successfully! 🐾"); cart.clear(); onOrderDone.run();
        }
    }

    @Override public void refresh() {}
}