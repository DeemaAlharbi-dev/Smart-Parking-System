package smartparkings;

import javafx.application.Application;
import static javafx.application.Application.launch;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

// JavaFX GUI for the Smart Parking System.
public class GUI extends Application {

    private static final String BTN_STYLE =
        "-fx-background-color: #7b2d8b; -fx-text-fill: white; " +
        "-fx-font-weight: bold; -fx-font-size: 13; -fx-cursor: hand;";

    private static final String BTN_REVENUE_STYLE =
        "-fx-background-color: #ad1457; -fx-text-fill: white; " +
        "-fx-font-weight: bold; -fx-font-size: 13; -fx-cursor: hand;";

    private static final String LABEL_STYLE =
        "-fx-text-fill: #4a0072; -fx-font-weight: bold;";

    @Override
    public void start(Stage stage) {
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(12);
        grid.setVgap(14);
        grid.setPadding(new Insets(30));
        grid.setStyle("-fx-background-color: #f3e5f5;");

        ColumnConstraints col1 = new ColumnConstraints(120);
        ColumnConstraints col2 = new ColumnConstraints(200);
        col1.setHalignment(HPos.RIGHT);
        col2.setHalignment(HPos.LEFT);
        grid.getColumnConstraints().addAll(col1, col2);

        // Title
        Label title = new Label("Smart Parking System");
        title.setStyle("-fx-font-size: 20; -fx-font-weight: bold; -fx-text-fill: #4a0072;");
        GridPane.setHalignment(title, HPos.CENTER);
        grid.add(title, 0, 0, 2, 1);

        // Vehicle Type
        Label lblType = new Label("Vehicle Type:");
        lblType.setStyle(LABEL_STYLE);
        grid.add(lblType, 0, 1);
        ComboBox<String> cbType = new ComboBox<>();
        cbType.getItems().addAll("Car", "Truck", "Motorcycle", "VIP Car");
        cbType.setValue("Car");
        cbType.setMaxWidth(Double.MAX_VALUE);
        grid.add(cbType, 1, 1);

        // Plate Number
        Label lblPlate = new Label("Plate Number:");
        lblPlate.setStyle(LABEL_STYLE);
        grid.add(lblPlate, 0, 2);
        TextField tfPlate = new TextField();
        tfPlate.setPromptText("6-8 letters/digits");
        grid.add(tfPlate, 1, 2);

        // Owner Name
        Label lblOwner = new Label("Owner Name:");
        lblOwner.setStyle(LABEL_STYLE);
        grid.add(lblOwner, 0, 3);
        TextField tfOwner = new TextField();
        tfOwner.setPromptText("Full name");
        grid.add(tfOwner, 1, 3);

        // Rate Per Hour
        Label lblRate = new Label("Rate Per Hour:");
        lblRate.setStyle(LABEL_STYLE);
        grid.add(lblRate, 0, 4);
        TextField tfRate = new TextField();
        tfRate.setPromptText("SAR");
        grid.add(tfRate, 1, 4);

        // Parked Hours
        Label lblHours = new Label("Parked Hours:");
        lblHours.setStyle(LABEL_STYLE);
        grid.add(lblHours, 0, 5);
        TextField tfHours = new TextField();
        tfHours.setPromptText("e.g. 2");
        grid.add(tfHours, 1, 5);

        // Valet Name (VIP Car only)
        Label lblValet = new Label("Valet Name:");
        lblValet.setStyle(LABEL_STYLE);
        TextField tfValet = new TextField();
        tfValet.setPromptText("Valet staff name");
        lblValet.setVisible(false);
        tfValet.setVisible(false);
        grid.add(lblValet, 0, 6);
        grid.add(tfValet, 1, 6);

        // Show/hide valet field based on type
        cbType.setOnAction(e -> {
            boolean isVIP = cbType.getValue().equals("VIP Car");
            lblValet.setVisible(isVIP);
            tfValet.setVisible(isVIP);
        });

        // Buttons
        Button btnAdd  = new Button("Add Vehicle");
        Button btnShow = new Button("Show Vehicles");
        btnAdd.setStyle(BTN_STYLE);
        btnShow.setStyle(BTN_STYLE);
        btnAdd.setMaxWidth(Double.MAX_VALUE);
        btnShow.setMaxWidth(Double.MAX_VALUE);
        GridPane.setHalignment(btnAdd,  HPos.CENTER);
        GridPane.setHalignment(btnShow, HPos.CENTER);
        grid.add(btnAdd,  0, 7);
        grid.add(btnShow, 1, 7);

        // Output area
        TextArea taOutput = new TextArea();
        taOutput.setPrefHeight(200);
        taOutput.setEditable(false);
        taOutput.setStyle("-fx-control-inner-background: #fce4ec; -fx-font-size: 12;");
        grid.add(taOutput, 0, 8, 2, 1);

        // Revenue button
        Button btnRevenue = new Button("Calculate Total Revenue");
        btnRevenue.setStyle(BTN_REVENUE_STYLE);
        btnRevenue.setMaxWidth(Double.MAX_VALUE);
        GridPane.setHalignment(btnRevenue, HPos.CENTER);
        grid.add(btnRevenue, 0, 9, 2, 1);

        // Team credits
        Label lblCredits = new Label("Developed by:");
        lblCredits.setStyle("-fx-text-fill: #7b2d8b; -fx-font-weight: bold; -fx-font-size: 11;");
        GridPane.setHalignment(lblCredits, HPos.CENTER);
        grid.add(lblCredits, 0, 10, 2, 1);

        Label lblNames = new Label("Deema Alharbi  |  Deem Alfarraj  |  Farah Alomran  |  Jory Alotaibi");
        lblNames.setStyle("-fx-text-fill: #4a0072; -fx-font-size: 11; -fx-font-style: italic;");
        GridPane.setHalignment(lblNames, HPos.CENTER);
        grid.add(lblNames, 0, 11, 2, 1);

        // Add Vehicle handler
        btnAdd.setOnAction(e -> {
            try {
                String plate = tfPlate.getText().trim().toUpperCase();
                String owner = tfOwner.getText().trim();

                if (plate.length() < 6 || plate.length() > 8) {
                    taOutput.setText("Error: Plate number must be 6-8 characters.");
                    return;
                }
                for (char c : plate.toCharArray()) {
                    if (!Character.isLetterOrDigit(c)) {
                        taOutput.setText("Error: Plate number must contain only letters and digits.");
                        return;
                    }
                }

                double rate  = Double.parseDouble(tfRate.getText().trim());
                int    hours = Integer.parseInt(tfHours.getText().trim());
                if (hours < 0) {
                    taOutput.setText("Error: Parked hours cannot be negative.");
                    return;
                }

                Vehicle vehicle;
                switch (cbType.getValue()) {
                    case "Truck":
                        vehicle = new Truck(plate, owner, rate);
                        break;
                    case "Motorcycle":
                        vehicle = new Motorcycle(plate, owner, rate);
                        break;
                    case "VIP Car":
                        String valet = tfValet.getText().trim();
                        if (valet.isEmpty()) {
                            taOutput.setText("Error: Valet name is required for VIP Car.");
                            return;
                        }
                        vehicle = new VIPCar(plate, owner, rate, valet);
                        break;
                    default:
                        vehicle = new Car(plate, owner, rate);
                }

                vehicle.setParkedHours(hours);
                Main.system.addVehicle(vehicle);
                taOutput.setText(cbType.getValue() + " added:\n" + vehicle.toString());
                tfPlate.clear();
                tfOwner.clear();
                tfRate.clear();
                tfHours.clear();
                tfValet.clear();

            } catch (NumberFormatException ex) {
                taOutput.setText("Error: Rate and Parked Hours must be valid numbers.");
            } catch (Exception ex) {
                taOutput.setText("Error: " + ex.getMessage());
            }
        });

        // Show Vehicles handler
        btnShow.setOnAction(e -> {
            StringBuilder sb = new StringBuilder();
            for (Vehicle v : Main.system.getVehicles()) {
                sb.append(v.toString());
                sb.append("\nFee: ").append(String.format("%.2f SAR", v.payFee()));
                sb.append("\n------------------\n");
            }
            if (sb.length() == 0) sb.append("No vehicles found.");
            taOutput.setText(sb.toString());
        });

        // Calculate Total Revenue handler
        btnRevenue.setOnAction(e -> {
            double total = 0;
            StringBuilder sb = new StringBuilder();
            for (Vehicle v : Main.system.getVehicles()) {
                double fee = v.payFee();
                total += fee;
                sb.append(String.format("%-10s | %-12s | %.2f SAR%n",
                    v.getClass().getSimpleName(), v.getPlateNumber(), fee));
            }
            if (Main.system.getVehicles().isEmpty()) {
                taOutput.setText("No vehicles found.");
            } else {
                taOutput.setText(sb.toString() +
                    "----------------------------------\n" +
                    String.format("Total Revenue: %.2f SAR  (%d vehicle(s))",
                        total, Main.system.getVehicles().size()));
            }
        });

        stage.setScene(new Scene(grid, 430, 690));
        stage.setTitle("Smart Parking System");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

