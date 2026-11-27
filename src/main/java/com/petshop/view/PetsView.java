package com.petshop.view;

import com.petshop.controller.PetShopController;
import com.petshop.model.Pet;
import javafx.collections.*;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class PetsView extends BaseView {
    private final boolean canManage;
    private final ObservableList<Pet> data = FXCollections.observableArrayList();
    private final Label totalLbl = new Label("0"), availLbl = new Label("0"), soldLbl = new Label("0");

    public PetsView(PetShopController controller, boolean canManage) {
        super(controller, "🐶 Pets"); this.canManage = canManage;
    }

    @Override
    public Region build() {
        FilteredList<Pet> filtered = new FilteredList<>(data, p -> true);
        TableView<Pet> table = newTable(filtered, "No pet found 🐾"); table.setFixedCellSize(62);
        table.getColumns().addAll(
                photoCol("Photo", 72, Pet::getPhotoPath),
                styledCol("Pet Profile", 220, p -> p, (c, p) -> {
                    Label n = new Label(p.getName()); n.setStyle("-fx-font-weight: bold; -fx-font-size: 14px; -fx-text-fill: " + BROWN + ";");
                    Label sub = new Label(p.getSpecies() + " • " + (p.getBreed() == null ? "Mixed" : p.getBreed())); sub.setStyle("-fx-font-size: 11px; -fx-text-fill: #8C735B;");
                    c.setGraphic(new VBox(2, n, sub));
                }),
                col("Age (mo)", 80, Pet::getAgeInMonths), moneyCol("Price", 135, Pet::getPrice),
                styledCol("Status", 110, Pet::isAvailable, (c, ok) -> { c.setAlignment(Pos.CENTER); c.setGraphic(ok ? pill("Available", "#E3F5EA", "#237A4B") : pill("Sold", "#FCE8E6", "#B83B3B")); }));

        TextField search = new TextField(); search.setPromptText("🔍 Search name, species or breed..."); search.setPrefWidth(270); search.setStyle(INPUT_STYLE);
        CheckBox onlyAvail = new CheckBox("Available only");
        Runnable filter = () -> {
            String q = search.getText().trim().toLowerCase();
            filtered.setPredicate(p -> (!onlyAvail.isSelected() || p.isAvailable()) && (q.isEmpty() || (p.getName() + " " + p.getSpecies() + " " + p.getBreed()).toLowerCase().contains(q)));
        };
        search.textProperty().addListener((o, a, b) -> filter.run()); onlyAvail.setOnAction(e -> filter.run());

        Button addBtn = new Button("+ Add Pet"), editBtn = new Button("Edit"), delBtn = new Button("Delete"), refBtn = new Button("↻");
        addBtn.setStyle(BTN_HONEY); editBtn.setStyle(BTN_SOFT); delBtn.setStyle(BTN_DANGER); refBtn.setStyle(BTN_SOFT);
        editBtn.disableProperty().bind(table.getSelectionModel().selectedItemProperty().isNull());
        delBtn.disableProperty().bind(table.getSelectionModel().selectedItemProperty().isNull());
        addBtn.setOnAction(e -> InventoryDialogs.petDialog(null).ifPresent(p -> { if (runSafely(() -> controller.addPet(p))) refresh(); }));
        editBtn.setOnAction(e -> { Pet s = table.getSelectionModel().getSelectedItem(); if (s != null) InventoryDialogs.petDialog(s).ifPresent(p -> { if (runSafely(() -> controller.updatePet(p))) refresh(); }); });
        delBtn.setOnAction(e -> { Pet s = table.getSelectionModel().getSelectedItem(); if (s != null && confirm("Delete pet", "Delete \"" + s.getName() + "\" permanently?") && runSafely(() -> controller.deletePet(s.getId()))) refresh(); });
        refBtn.setOnAction(e -> refresh());

        HBox stats = new HBox(14, statCard("🐾", "Total Pets", totalLbl, "#F5E8D5"), statCard("✨", "Ready for Home", availLbl, "#E3F5EA"), statCard("🏡", "Adopted / Sold", soldLbl, "#FCE8E6"));
        Region sp = new Region(); HBox.setHgrow(sp, Priority.ALWAYS);
        HBox bar = new HBox(10, onlyAvail, sp); bar.setAlignment(Pos.CENTER_LEFT);
        if (canManage) bar.getChildren().addAll(addBtn, editBtn, delBtn);
        bar.getChildren().add(refBtn);

        VBox box = new VBox(14, pageHeader("Pets", "Manage your furry friends & adoption status", search), stats, bar, table);
        VBox.setVgrow(table, Priority.ALWAYS); box.setPadding(new Insets(18));
        return box;
    }

    @Override
    public void refresh() {
        runSafely(() -> {
            data.setAll(controller.getAllPets());
            long av = data.stream().filter(Pet::isAvailable).count();
            totalLbl.setText(String.valueOf(data.size())); availLbl.setText(String.valueOf(av)); soldLbl.setText(String.valueOf(data.size() - av));
        });
    }
}