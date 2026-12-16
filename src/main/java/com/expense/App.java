package com.expense;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        // 標題
        Label titleLabel = new Label("攝氏轉華氏溫度換算器");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        // 輸入框與按鈕
        TextField celsiusField = new TextField();
        celsiusField.setPromptText("請輸入攝氏溫度 (例如: 25)");
        celsiusField.setPrefWidth(180);

        Button convertBtn = new Button("換算");
        convertBtn.setStyle("-fx-background-color: #1976d2; -fx-text-fill: white; -fx-font-weight: bold;");

        HBox inputBox = new HBox(10, celsiusField, convertBtn);
        inputBox.setAlignment(Pos.CENTER);

        // 結果顯示區
        Label resultLabel = new Label("請輸入溫度並點擊換算");
        resultLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #333333; -fx-font-weight: bold;");

        // 計算物件
        Temperature temp = new Temperature();

        // 按鈕點擊事件
        convertBtn.setOnAction(e -> {
            try {
                String text = celsiusField.getText().trim();
                if (text.isEmpty()) {
                    resultLabel.setText("請先輸入攝氏溫度！");
                    resultLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #d32f2f; -fx-font-weight: bold;");
                    return;
                }

                double c = Double.parseDouble(text);
                temp.setCelsius(c);
                double f = temp.toFahrenheit();
                String advice = temp.suggest();

                // 格式化輸出：例如「77.0°F，舒適」
                resultLabel.setText(String.format("%.1f°F，%s", f, advice));
                resultLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: #1565c0; -fx-font-weight: bold;");

            } catch (NumberFormatException ex) {
                resultLabel.setText("輸入錯誤，請輸入有效的數字！");
                resultLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #d32f2f; -fx-font-weight: bold;");
            }
        });

        // 支援在輸入框直接按 Enter 觸發換算
        celsiusField.setOnAction(e -> convertBtn.fire());

        // 主畫面排版
        VBox root = new VBox(20, titleLabel, inputBox, resultLabel);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));

        Scene scene = new Scene(root, 400, 240);
        stage.setTitle("溫度換算系統");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
