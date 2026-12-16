package mis.javafx;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.net.URL;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class AppHsrFare extends Application {

    public void start(Stage primaryStage) {
        HsrFare fareCalc = new HsrFare();

        Label lblFrom = new Label("起點站：");
        ComboBox<String> cboFrom = new ComboBox<>();
        cboFrom.getItems().addAll(fareCalc.getStations());
        cboFrom.setValue("台北");

        Label lblTo = new Label("終點站：");
        ComboBox<String> cboTo = new ComboBox<>();
        cboTo.getItems().addAll(fareCalc.getStations());
        cboTo.setValue("台中");

        Label lblCount = new Label("張數：");
        TextField txtCount = new TextField("1");

        CheckBox chkChild = new CheckBox("孩童票（半價）");
        Button btnQuery = new Button("查詢");

        Label lblResult = new Label("請選擇起訖站與張數後按「查詢」");
        lblResult.getStyleClass().add("result-label");

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(12);
        grid.setAlignment(Pos.CENTER);
        grid.getStyleClass().add("root-pane");

        grid.add(lblFrom, 0, 0);
        grid.add(cboFrom, 1, 0);
        grid.add(lblTo, 0, 1);
        grid.add(cboTo, 1, 1);
        grid.add(lblCount, 0, 2);
        grid.add(txtCount, 1, 2);
        grid.add(chkChild, 1, 3);
        grid.add(btnQuery, 1, 4);
        grid.add(lblResult, 0, 5, 2, 1);
        ImageView img = new ImageView(new Image(getClass().getResource("/imageHSR.jpg").toExternalForm()));
        img.setFitWidth(200);
        img.setPreserveRatio(true);
        grid.add(img, 0, 6, 2, 1);

        btnQuery.setOnAction(e -> {
            int fromIndex = cboFrom.getSelectionModel().getSelectedIndex();
            int toIndex = cboTo.getSelectionModel().getSelectedIndex();

            if (fromIndex == toIndex) {
                lblResult.setText("起點和終點不能相同");
                return;
            }

            try {
                int count = Integer.parseInt(txtCount.getText().trim());
                if (count <= 0) {
                    lblResult.setText("請輸入大於 0 的整數張數！");
                    return;
                }

                fareCalc.setTrip(fromIndex, toIndex);
                int unitFare = fareCalc.getFare(chkChild.isSelected());
                int totalFare = unitFare * count;
                String ticketType = chkChild.isSelected() ? "孩童票" : "全票";

                lblResult.setText(String.format(
                        "%s → %s（%s %d 張）：單張 %d 元，總價 %d 元",
                        fareCalc.getStations()[fromIndex],
                        fareCalc.getStations()[toIndex],
                        ticketType,
                        count,
                        unitFare,
                        totalFare
                ));
            } catch (NumberFormatException ex) {
                lblResult.setText("請輸入數字！");
            }
        });

        Scene scene = new Scene(grid, 420, 300);
        URL cssUrl = getClass().getResource("/style.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        }

        primaryStage.setTitle("高鐵票價查詢");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
