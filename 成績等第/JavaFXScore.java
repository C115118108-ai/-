import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class JavaFXScore extends Application {

    @Override
    public void start(Stage stage) {
        TextField chineseField = new TextField("80");
        TextField englishField = new TextField("90");
        TextField mathField = new TextField("70");

        Button calcButton = new Button("計算");
        Label resultLabel = new Label("等待計算");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER_LEFT);

        grid.add(new Label("國文："), 0, 0);
        grid.add(chineseField, 1, 0);
        grid.add(new Label("英文："), 0, 1);
        grid.add(englishField, 1, 1);
        grid.add(new Label("數學："), 0, 2);
        grid.add(mathField, 1, 2);

        calcButton.setOnAction(e -> {
            try {
                int c = Integer.parseInt(chineseField.getText().trim());
                int en = Integer.parseInt(englishField.getText().trim());
                int m = Integer.parseInt(mathField.getText().trim());

                Score score = new Score();
                score.setScores(c, en, m);
                resultLabel.setText(String.format("平均 %.1f，等第 %s", score.getAverage(), score.getGrade()));
            } catch (NumberFormatException ex) {
                resultLabel.setText("請輸入整數分數");
            }
        });

        VBox root = new VBox(12, grid, calcButton, resultLabel);
        root.setPadding(new Insets(18));
        root.setAlignment(Pos.CENTER_LEFT);

        stage.setTitle("成績等第計算器");
        stage.setScene(new Scene(root, 260, 230));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}