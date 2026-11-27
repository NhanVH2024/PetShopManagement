package com.petshop.view;

import static com.petshop.view.BaseView.*;

import com.petshop.model.*;
import java.io.File;
import java.nio.file.*;
import java.util.Optional;
import java.util.function.Supplier;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;

public final class InventoryDialogs {
    private static final ButtonType SAVE = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
    private InventoryDialogs() {}

    private static GridPane form(String[] labels, Node[] fields) {
        GridPane g = new GridPane(); g.setHgap(10); g.setVgap(10); g.setPadding(new Insets(10));
        for (int i = 0; i < labels.length; i++) {
            g.add(new Label(labels[i]), 0, i); g.add(fields[i], 1, i);
            GridPane.setHgrow(fields[i], Priority.ALWAYS);
            if (fields[i] instanceof Region r) r.setPrefWidth(260);
        }
        return g;
    }

    public static <T> Optional<T> showForm(String title, GridPane form, Supplier<T> build) {
        Label err = new Label(); err.setStyle("-fx-text-fill: " + DANGER + ";");
        Dialog<T> d = new Dialog<>(); d.setTitle(title);
        d.getDialogPane().getButtonTypes().addAll(SAVE, ButtonType.CANCEL);
        d.getDialogPane().setStyle("-fx-background-color: " + BG_CREAM + ";");
        d.getDialogPane().setContent(new VBox(6, form, err));
        Button saveBtn = (Button) d.getDialogPane().lookupButton(SAVE); saveBtn.setStyle(BTN_HONEY);
        saveBtn.addEventFilter(ActionEvent.ACTION, ev -> { try { build.get(); } catch (IllegalArgumentException ex) { err.setText(ex.getMessage()); ev.consume(); } });
        d.setResultConverter(bt -> bt == SAVE ? build.get() : null);
        return d.showAndWait();
    }

    public static Optional<Pet> petDialog(Pet e) {
        TextField name = new TextField(e == null ? "" : e.getName());
        ComboBox<String> species = new ComboBox<>(FXCollections.observableArrayList("Dog", "Cat", "Bird", "Fish", "Other"));
        species.setEditable(true); species.setValue(e == null ? "Dog" : e.getSpecies());
        TextField breed = new TextField(e == null || e.getBreed() == null ? "" : e.getBreed());
        TextField age = new TextField(e == null ? "" : String.valueOf(e.getAgeInMonths()));
        TextField price = new TextField(e == null ? "" : String.valueOf(e.getPrice()));
        CheckBox avail = new CheckBox("Available for sale"); avail.setSelected(e == null || e.isAvailable());
        TextField photo = new TextField(e == null || e.getPhotoPath() == null ? "" : e.getPhotoPath().replace("\"", ""));
        photo.setEditable(false); photo.setPromptText("No image selected"); HBox.setHgrow(photo, Priority.ALWAYS);
        Button browse = new Button("📁 Choose..."); browse.setStyle(BTN_SOFT);
        browse.setOnAction(ev -> {
            FileChooser fc = new FileChooser(); fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg", "*.gif"));
            File f = fc.showOpenDialog(browse.getScene().getWindow());
            if (f != null) try {
                Files.createDirectories(Path.of("pet_images"));
                String rel = "pet_images/" + System.currentTimeMillis() + "_" + f.getName();
                Files.copy(f.toPath(), Path.of(rel), StandardCopyOption.REPLACE_EXISTING); photo.setText(rel);
            } catch (Exception ex) { photo.setText(f.getPath()); }
        });
        return showForm(e == null ? "🐾 Add Pet" : "🐾 Edit Pet", form(new String[]{"Name *", "Species *", "Breed", "Age (months)", "Price (VND) *", "", "Photo"}, new Node[]{name, species, breed, age, price, avail, new HBox(6, photo, browse)}),
                () -> { String n = name.getText().trim(), sp = species.getEditor().getText().trim(); if (n.isEmpty() || sp.isEmpty()) throw new IllegalArgumentException("Name and species are required."); return new Pet(e == null ? 0 : e.getId(), n, parseNumber(price.getText(), "Price", 1), sp, breed.getText().trim(), (int) parseNumber(age.getText(), "Age", 0), avail.isSelected(), photo.getText().trim()); });
    }

    public static Optional<Product> productDialog(Product e) {
        TextField name = new TextField(e == null ? "" : e.getName());
        ComboBox<String> cat = new ComboBox<>(FXCollections.observableArrayList("Food", "Accessory", "Care", "Other"));
        cat.setEditable(true); cat.setValue(e == null ? "Food" : e.getCategory());
        TextField price = new TextField(e == null ? "" : String.valueOf(e.getPrice()));
        TextField stock = new TextField(e == null ? "" : String.valueOf(e.getStock()));
        return showForm(e == null ? "🦴 Add Product" : "🦴 Edit Product", form(new String[]{"Name *", "Category *", "Price (VND) *", "Stock *"}, new Node[]{name, cat, price, stock}),
                () -> { String n = name.getText().trim(), c = cat.getEditor().getText().trim(); if (n.isEmpty() || c.isEmpty()) throw new IllegalArgumentException("Name and category are required."); return new Product(e == null ? 0 : e.getId(), n, parseNumber(price.getText(), "Price", 1), c, (int) parseNumber(stock.getText(), "Stock", 0)); });
    }

    public static Optional<Customer> customerDialog() {
        TextField name = new TextField(), phone = new TextField(), email = new TextField(), address = new TextField();
        return showForm("❤️ Add Customer", form(new String[]{"Name *", "Phone", "Email", "Address"}, new Node[]{name, phone, email, address}),
                () -> { String n = name.getText().trim(), ph = phone.getText().trim(), em = email.getText().trim(); if (n.isEmpty()) throw new IllegalArgumentException("Name is required."); if (!ph.isEmpty() && !ph.matches("[0-9+ ]{8,15}")) throw new IllegalArgumentException("Phone must contain 8-15 digits."); if (!em.isEmpty() && !em.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+")) throw new IllegalArgumentException("Email is not valid."); return new Customer(0, n, ph, em, address.getText().trim()); });
    }
}