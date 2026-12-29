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

public class GradeApp extends Application {

    @Override
    public void start(Stage stage) {
        Label chineseLabel = new Label("國文：");
        TextField chineseField = new TextField();
        chineseField.setPromptText("輸入國文分數");

        Label englishLabel = new Label("英文：");
        TextField englishField = new TextField();
        englishField.setPromptText("輸入英文分數");

        Label mathLabel = new Label("數學：");
        TextField mathField = new TextField();
        mathField.setPromptText("輸入數學分數");

        Button calcButton = new Button("計算");
        Label resultLabel = new Label("等待輸入分數");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);

        grid.add(chineseLabel, 0, 0);
        grid.add(chineseField, 1, 0);
        grid.add(englishLabel, 0, 1);
        grid.add(englishField, 1, 1);
        grid.add(mathLabel, 0, 2);
        grid.add(mathField, 1, 2);

        calcButton.setOnAction(e -> {
            try {
                int chinese = Integer.parseInt(chineseField.getText().trim());
                int english = Integer.parseInt(englishField.getText().trim());
                int math = Integer.parseInt(mathField.getText().trim());

                Score score = new Score();
                score.setScores(chinese, english, math);

                double avg = score.getAverage();
                String grade = score.getGrade();

                resultLabel.setText(String.format("平均 %.1f，等第 %s", avg, grade));
            } catch (NumberFormatException ex) {
                resultLabel.setText("請輸入有效的整數分數");
            }
        });

        VBox root = new VBox(15, grid, calcButton, resultLabel);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 340, 240);
        stage.setTitle("成績等第");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}