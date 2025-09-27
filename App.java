package fx;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.Labeled;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputControl;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class App extends Application {

    private Button btn_calculate, btn_export;
    private Label lbl_initialBlance, lbl_interesRate, lbl_year, lbl_yearsHint,
            lbl_cye, lbl_cyeHint, lbl_totalBlance,
            lbl_totalBlanceHint;
    private TextField tf_initailBlance, tf_intesRate;
    private TextArea ta_history;
    private double blance;
    private int year;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        btn_calculate = new Button("Calculat");
        btn_calculate.setMaxWidth(Double.MAX_VALUE);
        btn_export = new Button("Export");
        btn_export.setMaxWidth(Double.MAX_VALUE);
        lbl_initialBlance = new Label("Initial blance");
        lbl_interesRate = new Label("Interest Rate");
        lbl_year = new Label("0");
        lbl_yearsHint = new Label("year");
        lbl_cye = new Label("0");
        lbl_cyeHint = new Label("Curent year earing");
        lbl_totalBlance = new Label("0");
        lbl_totalBlanceHint = new Label("Total blance");

        tf_initailBlance = new TextField();
        tf_intesRate = new TextField();
        ta_history = new TextArea();

        //line1m
        HBox inputPane = new HBox(10, lbl_initialBlance, tf_initailBlance, lbl_interesRate, tf_intesRate);
        inputPane.setAlignment(Pos.CENTER);
        //line 2
        //line 3
        VBox yearPane = new VBox(10, lbl_year, lbl_yearsHint);
        yearPane.setAlignment(Pos.CENTER);
        VBox cyePane = new VBox(10, lbl_cye, lbl_cyeHint);
        cyePane.setAlignment(Pos.CENTER);
        VBox totalBlancePane = new VBox(10, lbl_totalBlance, lbl_totalBlanceHint);
        totalBlancePane.setAlignment(Pos.CENTER);
        HBox OutputPane = new HBox(10, yearPane, cyePane, totalBlancePane);
        OutputPane.setAlignment(Pos.CENTER);

        VBox rootPane = new VBox(10, inputPane, btn_calculate, OutputPane, ta_history, btn_export);
        rootPane.setAlignment(Pos.CENTER);
        rootPane.setMinSize(500, 500);

        setPadding(8, lbl_initialBlance, tf_initailBlance, lbl_interesRate, tf_intesRate,
                lbl_year, lbl_yearsHint, lbl_cye, lbl_cyeHint, lbl_totalBlance, lbl_totalBlanceHint,
                ta_history, btn_export, btn_calculate);
        setFontSize(16, lbl_initialBlance, tf_initailBlance, lbl_interesRate, tf_intesRate,
                lbl_year, lbl_yearsHint, lbl_cye, lbl_cyeHint, lbl_totalBlance, lbl_totalBlanceHint,
                ta_history, btn_export, btn_calculate);
        setFontSize(40, lbl_year, lbl_cye, lbl_totalBlance);
        lbl_year.setStyle("-fx-font-weight:bold;-fx-text-fill:red");
        lbl_yearsHint.setStyle("-fx-text-fill:red");
        lbl_cye.setStyle("-fx-font-weight:bold;-fx-text-fill:red");
        lbl_cyeHint.setStyle("-fx-text-fill:red");
        lbl_totalBlance.setStyle("-fx-font-weight:bold;-fx-text-fill:red");
        lbl_totalBlanceHint.setStyle("-fx-text-fill:red");
        btn_calculate.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent t) {
                double initailBlance = Double.parseDouble(tf_initailBlance.getText().trim());
                double intesRate = Double.parseDouble(tf_intesRate.getText().trim());
                if (year == 0) {
                    blance = initailBlance;
                }
                year++;
                double cye = blance * intesRate / 100;
                blance += cye;
                lbl_year.setText(String.valueOf(year));
                lbl_cye.setText(String.format("$%,.2f", cye));
                lbl_totalBlance.setText(String.format("$%,.2f", blance));
//                ta_history.appendText("Year #: " + year + " you earned: "
//                        + lbl_cye.setText(String.format("$%,.2f", cye)) + " and you  total blance "
//                        + lbl_totalBlance.setText(String.format("$%,.2f", blance)););
 ta_history.appendText("Year #" + year + ": You earned " + lbl_cye.getText() 
                    + " and your total balance is " + lbl_totalBlance.getText() + "\n");
}
            
        });
         btn_export.setOnAction(new EventHandler<ActionEvent>(){
            @Override
            public void handle(ActionEvent t) {
              FileChooser fc =new FileChooser();
              fc.setTitle("Save investment file");
              
              fc.getExtensionFilters().addAll(new FileChooser.ExtensionFilter("text file",".txt"));
              File f = fc.showSaveDialog(stage);
              try(PrintWriter pw =new PrintWriter(f)) {
          pw.println(ta_history.getText());
              } catch (FileNotFoundException ex) {
                   
                }
            
              } });
        Scene scene = new Scene(rootPane);
        
        stage.setScene(scene);
        stage.setTitle("Investment app");
        stage.show();
    }

    private void setPadding(double padding, Control... controls) {
        for (Control c : controls) {
            c.setPadding(new Insets(padding));
        }
    }

    private void setPadding(double top, double right, double bottom, double left, Control... controls) {
        for (Control c : controls) {
            c.setPadding(new Insets(top, right, bottom, left));
        }
    }

    private void setFontSize(double size, Control... controls) {
        for (Control c : controls) {
            if (c instanceof TextInputControl) {
                ((TextInputControl) c).setFont(new Font(size));
            } else if (c instanceof Labeled) {
                ((Labeled) c).setFont(new Font(size));
            }
        }
    }
}
