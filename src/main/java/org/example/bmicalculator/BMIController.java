package org.example.bmicalculator;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.text.DecimalFormat;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Map;

public class BMIController {
    @FXML
    private Label lblWeight;
    @FXML
    private TextField tfWeight;
    @FXML
    private Label lblHeight;
    @FXML
    private TextField tfHeight;
    @FXML
    private Button btnCalculate;
    @FXML
    private Label lblResult;
    @FXML
    private Label lblLocalTime;
    @FXML
    private Button button1;
    @FXML
    private Button button2;
    @FXML
    private Button button3;
    @FXML
    private Button button4;

    private Map<String, String> localizedStrings;
    private Locale currentLanguage;


    public void initialize() {
        onLoadLanguage("en","US");
    }

    public void onLoadLanguage(String lang, String country) {
        Locale mylocale = new Locale(lang, country);
        localizedStrings = LocalizationService.getLocalizedStrings(mylocale);
        currentLanguage = mylocale;

        lblHeight.setText(localizedStrings.getOrDefault("height", "Height"));
        //lblHeight.setText(rb.getString("lblHeight.text"));

        lblWeight.setText(localizedStrings.getOrDefault("weight", "Weight"));
        //lblWeight.setText(rb.getString("lblWeight.text"));

        btnCalculate.setText(localizedStrings.getOrDefault("calculate", "Calculate BMI"));
        //btnCalculate.setText(rb.getString("btnCalculate.text"));

        lblResult.setText(localizedStrings.getOrDefault("result", "Calculate BMI"));
        //lblResult.setText(rb.getString("lblResult.text"));

        button1.setText(localizedStrings.getOrDefault("button1", "English"));
        //button1.setText(rb.getString("button1.text"));

        button2.setText(localizedStrings.getOrDefault("button2", "French"));
        //button2.setText(rb.getString("button2.text"));

        button3.setText(localizedStrings.getOrDefault("button3", "Urdu"));
        //button3.setText(rb.getString("button3.text"));

        button4.setText(localizedStrings.getOrDefault("button3", "Vietnamese"));
        //button4.setText(rb.getString("button4.text"));

        updateDate(country);
    }

    private void updateDate(String country) {
        String zoneId;

        switch (country) {
            case "US" -> zoneId = "America/New_York";
            case "FR" -> zoneId = "Europe/Paris";
            case "IR" -> zoneId = "Asia/Kerachi";
            case "VI" -> zoneId = "Asia/Bangkok";
            default -> zoneId = "UTC";
        }

        ZonedDateTime zonedDateTime = ZonedDateTime.now(ZoneId.of(zoneId));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss - zzzz", Locale.ENGLISH);
        lblLocalTime.setText(localizedStrings.getOrDefault("localTime", "Local time") + " " + zoneId + ": " + zonedDateTime.format(formatter));
        //lblLocalTime.setText(rb.getString("lblLocalTime.text") + zoneId + ": " + zonedDateTime.format(formatter));
    }


    @FXML
    protected void calculateBMI() {
        try {
            double weight = Double.parseDouble(tfWeight.getText());
            double height = Double.parseDouble(tfHeight.getText()) / 100.0;
            double bmi = weight / (height * height);
            DecimalFormat df = new DecimalFormat("#0.00");
            lblResult.setText(localizedStrings.getOrDefault("result", "Your BMI is") + " " + df.format(bmi));

            // Save to database
            String language =  currentLanguage.getLanguage(); // or store current locale
            BMIResultService.saveResult(weight, height * 100, bmi, language);

        } catch (NumberFormatException e) {
            lblResult.setText(localizedStrings.getOrDefault("invalid", "Invalid input"));
        }

    }

    public void onCalculateClick(ActionEvent actionEvent) {
        calculateBMI();
    }

    public void onENClick(ActionEvent actionEvent) {
        onLoadLanguage("en","US");
    }

    public void onFRClick(ActionEvent actionEvent) {
        onLoadLanguage("fr","FR");
    }

    public void onURClick(ActionEvent actionEvent) {
        onLoadLanguage("ur","PA");
    }

    public void onVIClick(ActionEvent actionEvent) {
        onLoadLanguage("vi","VI");
    }
}