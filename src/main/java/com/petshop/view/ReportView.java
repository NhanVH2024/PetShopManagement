package com.petshop.view;

import com.petshop.controller.PetShopController;
import java.time.LocalDate;
import java.util.Map;
import javafx.geometry.*;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;

public class ReportView extends BaseView {
    private final DatePicker from = new DatePicker(LocalDate.now().minusDays(6)), to = new DatePicker(LocalDate.now());
    private final BarChart<String, Number> chart = new BarChart<>(new CategoryAxis(), new NumberAxis());
    private final Label totalLbl = new Label("0 VND"), daysLbl = new Label("0 days");

    public ReportView(PetShopController controller) { super(controller, "📊 Revenue"); }

    @Override
    public Region build() {
        chart.getXAxis().setLabel("Date"); chart.getYAxis().setLabel("Revenue (VND)");
        chart.setTitle("Daily Revenue Trend"); chart.setLegendVisible(false); chart.setAnimated(false); chart.setStyle(CARD);
        VBox.setVgrow(chart, Priority.ALWAYS);
        Button loadBtn = new Button("Show Report"); loadBtn.setStyle(BTN_HONEY); loadBtn.setOnAction(e -> refresh());

        HBox filterBar = new HBox(10, new Label("From:"), from, new Label("To:"), to, loadBtn);
        filterBar.setAlignment(Pos.CENTER_LEFT); filterBar.setPadding(new Insets(10, 14, 10, 14)); filterBar.setStyle(CARD);
        HBox stats = new HBox(14, statCard("💰", "Total Revenue", totalLbl, "#E3F5EA"), statCard("📅", "Active Sales Days", daysLbl, "#F5E8D5"));

        VBox box = new VBox(14, pageHeader("Revenue Report", "Track daily sales & store performance", filterBar), stats, chart);
        box.setPadding(new Insets(18));
        return box;
    }

    @Override
    public void refresh() {
        LocalDate s = from.getValue(), t = to.getValue();
        if (s == null || t == null) { alert(Alert.AlertType.WARNING, "Warning", "Please choose both start and end date."); return; }
        if (s.isAfter(t)) { alert(Alert.AlertType.WARNING, "Warning", "Start date must not be after end date."); return; }
        runSafely(() -> {
            Map<String, Long> report = controller.getDailyRevenue(s.toString(), t.toString());
            XYChart.Series<String, Number> series = new XYChart.Series<>();
            long sum = 0;
            for (var en : report.entrySet()) { series.getData().add(new XYChart.Data<>(en.getKey(), en.getValue())); sum += en.getValue(); }
            chart.getData().setAll(series);
            totalLbl.setText(report.isEmpty() ? "0 VND" : money(sum));
            daysLbl.setText(report.size() + " days");
        });
    }
}