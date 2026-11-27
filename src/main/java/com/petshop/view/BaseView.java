package com.petshop.view;

import com.petshop.controller.*;
import java.io.File;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.function.*;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.collections.transformation.*;
import javafx.geometry.*;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;

public abstract class BaseView {
    protected static final String BG_CREAM = "#F7F1E8", BROWN = "#4A2E16", HONEY = "#C89B54", DANGER = "#C94A4A";
    protected static final String CARD = "-fx-background-color: white; -fx-background-radius: 0; -fx-border-color: #E2D3C1; -fx-effect: dropshadow(gaussian, rgba(74,46,22,0.08), 10, 0, 0, 2);";
    protected static final String BTN_HONEY = "-fx-background-color: " + HONEY + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 0; -fx-padding: 8 16; -fx-cursor: hand;";
    protected static final String BTN_SOFT = "-fx-background-color: #F2E8DA; -fx-text-fill: " + BROWN + "; -fx-font-weight: bold; -fx-background-radius: 0; -fx-padding: 8 14; -fx-cursor: hand;";
    protected static final String BTN_DANGER = "-fx-background-color: " + DANGER + "; -fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 0; -fx-padding: 8 14; -fx-cursor: hand;";
    protected static final String INPUT_STYLE = "-fx-background-color: #FAF6F0; -fx-background-radius: 0; -fx-border-color: #D6C5B2; -fx-padding: 7 12;";
    protected static final int LOW_STOCK = 5;
    private static final NumberFormat MONEY = NumberFormat.getInstance(Locale.of("vi", "VN"));

    protected final PetShopController controller;
    private final String menuTitle;

    protected BaseView(PetShopController controller, String menuTitle) {
        this.controller = controller; this.menuTitle = menuTitle;
    }

    public String getMenuTitle() { return menuTitle; }
    public abstract Region build();
    public abstract void refresh();

    protected static String money(long v) { return MONEY.format(v) + " VND"; }
    protected static long parseNumber(String text, String field, long min) {
        try {
            long v = Long.parseLong(text.trim());
            if (v < min) throw new IllegalArgumentException(field + " must be >= " + min + ".");
            return v;
        } catch (NumberFormatException ex) { throw new IllegalArgumentException(field + " must be a whole number."); }
    }
    protected HBox pageHeader(String title, String sub, Node right) {
        Label t = new Label(title); t.setStyle("-fx-font-size: 22px; -fx-font-weight: bold; -fx-text-fill: " + BROWN + ";");
        Label s = new Label(sub); s.setStyle("-fx-font-size: 12px; -fx-text-fill: #8C735B;");
        Region sp = new Region(); HBox.setHgrow(sp, Priority.ALWAYS);
        HBox h = new HBox(12, new VBox(2, t, s), sp); h.setAlignment(Pos.CENTER_LEFT);
        if (right != null) h.getChildren().add(right);
        return h;
    }
    protected VBox statCard(String icon, String label, Label valueLbl, String tint) {
        Label ic = new Label(icon); ic.setStyle("-fx-background-color: " + tint + "; -fx-padding: 8 11; -fx-font-size: 15px;");
        valueLbl.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: " + BROWN + ";");
        Label lb = new Label(label); lb.setStyle("-fx-font-size: 12px; -fx-text-fill: #8C735B;");
        VBox box = new VBox(6, new HBox(10, ic, new VBox(2, valueLbl, lb)));
        box.setPadding(new Insets(12, 16, 12, 16)); box.setStyle(CARD); HBox.setHgrow(box, Priority.ALWAYS);
        return box;
    }
    protected static Label pill(String text, String bg, String fg) {
        Label l = new Label(text); l.setStyle("-fx-background-color: " + bg + "; -fx-text-fill: " + fg + "; -fx-font-weight: bold; -fx-font-size: 11px; -fx-padding: 4 10;");
        return l;
    }
    protected static <T> TableView<T> newTable(FilteredList<T> src, String empty) {
        TableView<T> tv = new TableView<>(); SortedList<T> sorted = new SortedList<>(src);
        sorted.comparatorProperty().bind(tv.comparatorProperty()); tv.setItems(sorted);
        tv.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN); tv.setPlaceholder(new Label(empty));
        tv.setStyle(CARD + "-fx-table-cell-border-color: #F0E6D8; -fx-selection-bar: #F5E8D5; -fx-selection-bar-non-focused: #FAF2E6;");
        return tv;
    }
    protected static <T, V> TableColumn<T, V> col(String title, double w, Function<T, V> fn) {
        TableColumn<T, V> c = new TableColumn<>(title); c.setPrefWidth(w); c.setCellValueFactory(cd -> new ReadOnlyObjectWrapper<>(fn.apply(cd.getValue()))); return c;
    }
    protected static <T, V> TableColumn<T, V> styledCol(String title, double w, Function<T, V> fn, BiConsumer<TableCell<T, V>, V> painter) {
        TableColumn<T, V> c = col(title, w, fn);
        c.setCellFactory(tc -> new TableCell<>() { @Override protected void updateItem(V v, boolean empty) { super.updateItem(v, empty); if (empty || v == null) { setText(null); setGraphic(null); setStyle(""); } else painter.accept(this, v); } });
        return c;
    }
    protected static <T> TableColumn<T, Long> moneyCol(String title, double w, Function<T, Long> fn) {
        return styledCol(title, w, fn, (cell, v) -> { cell.setText(money(v)); cell.setAlignment(Pos.CENTER_RIGHT); cell.setStyle("-fx-font-weight: bold; -fx-text-fill: " + BROWN + ";"); });
    }
    protected static <T> TableColumn<T, String> photoCol(String title, double w, Function<T, String> fn) {
        return styledCol(title, w, fn, (cell, path) -> {
            cell.setAlignment(Pos.CENTER); String clean = path.trim().replace("\"", ""); File f = new File(clean);
            var res = f.exists() ? null : BaseView.class.getResource(clean.startsWith("/") ? clean : "/" + clean);
            String uri = f.exists() ? f.toURI().toString() : (res != null ? res.toExternalForm() : null);
            if (uri != null) cell.setGraphic(new ImageView(new Image(uri, 44, 44, true, true)));
            else { Label l = new Label("🐾"); l.setStyle("-fx-background-color: #F5E8D5; -fx-padding: 10;"); cell.setGraphic(l); }
        });
    }
    protected static boolean runSafely(Runnable action) {
        try { action.run(); return true; } catch (PetShopException ex) { alert(Alert.AlertType.ERROR, "Error", ex.getMessage()); } catch (Exception ex) { alert(Alert.AlertType.ERROR, "System error", ex.getMessage()); } return false;
    }
    protected static void alert(Alert.AlertType type, String title, String msg) { Alert a = new Alert(type, msg, ButtonType.OK); a.setTitle(title); a.setHeaderText(null); a.showAndWait(); }
    protected static boolean confirm(String title, String msg) { Alert a = new Alert(Alert.AlertType.CONFIRMATION, msg, ButtonType.YES, ButtonType.NO); a.setTitle(title); a.setHeaderText(null); return a.showAndWait().orElse(ButtonType.NO) == ButtonType.YES; }
}